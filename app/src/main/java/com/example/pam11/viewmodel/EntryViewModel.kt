package com.example.pam11.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.pam11.modeldata.DetailSiswa
import com.example.pam11.modeldata.UIStateSiswa
import com.example.pam11.modeldata.toDataSiswa
import com.example.pam11.repositori.RepositoryDataSiswa
import retrofit2.Response

class EntryViewModel(private val repositoryDataSiswa: RepositoryDataSiswa): ViewModel() {
    var uiStateSiswa by mutableStateOf(UIStateSiswa())
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    var isSubmitting by mutableStateOf(false)
        private set

    //Fungsi untuk memvalidasi input
    private fun validasiInput(uiState: DetailSiswa = uiStateSiswa.detailSiswa ): Boolean {
        return with(uiState) {
            nama.isNotBlank() && alamat.isNotBlank() && telpon.isNotBlank()
        }
    }
    //Fungsi untuk menangani saat ada perubahan pada text input
    fun updateUiState(detailSiswa: DetailSiswa) {
        errorMessage = null
        uiStateSiswa =
            UIStateSiswa(detailSiswa = detailSiswa, isEntryValid = validasiInput(detailSiswa))
    }

    /* Fungsi untuk menyimpan data yang di-entry */
    suspend fun addSiswa(): Boolean {
        if (!validasiInput()) return false
        isSubmitting = true
        errorMessage = null
        return try {
            val sip: Response<Void> = repositoryDataSiswa.postDataSiswa(
                uiStateSiswa.detailSiswa.toDataSiswa()
            )
            if (sip.isSuccessful) {
                println("Sukses Tambah Data : ${sip.message()}")
                true
            } else {
                val err = "Gagal tambah data (${sip.code()}): ${sip.message()}"
                println(err)
                errorMessage = err
                false
            }
        } catch (e: Exception) {
            val err = "Gagal terhubung ke server: ${e.localizedMessage ?: e.javaClass.simpleName}"
            println(err)
            errorMessage = err
            false
        } finally {
            isSubmitting = false
        }
    }
}