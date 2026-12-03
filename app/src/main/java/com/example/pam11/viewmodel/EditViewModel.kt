package com.example.pam11.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pam11.modeldata.DetailSiswa
import com.example.pam11.modeldata.UIStateSiswa
import com.example.pam11.modeldata.toDataSiswa
import com.example.pam11.modeldata.toUiStateSiswa
import com.example.pam11.repositori.RepositoryDataSiswa
import com.example.pam11.uicontroller.route.DestinasiDetail
import kotlinx.coroutines.launch
import retrofit2.Response
class EditViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoryDataSiswa: RepositoryDataSiswa
) : ViewModel() {

    var uiStateSiswa by mutableStateOf(UIStateSiswa())
        private set

    private val idSiswa: Int = checkNotNull(savedStateHandle[DestinasiDetail.itemIdArg])

    init {
        viewModelScope.launch {
            try {
                uiStateSiswa = repositoryDataSiswa.getSatuSiswa(idSiswa)
                    .toUiStateSiswa(isEntryValid = true)
            } catch (e: Exception) {
                println("Gagal memuat data siswa: ${e.localizedMessage}")
            }
        }
    }

    fun updateUiState(detailSiswa: DetailSiswa) {
        uiStateSiswa =
            UIStateSiswa(detailSiswa = detailSiswa, isEntryValid = validasiInput(uiState = detailSiswa))
    }

    private fun validasiInput(uiState: DetailSiswa = uiStateSiswa.detailSiswa): Boolean {
        return with(receiver = uiState) {
            nama.isNotBlank() && alamat.isNotBlank() && telpon.isNotBlank()
        }
    }

    suspend fun editSatuSiswa() {
        if (validasiInput(uiStateSiswa.detailSiswa)) {
            try {
                val call: Response<Void> = repositoryDataSiswa.editSatuSiswa(
                    idSiswa,
                    dataSiswa = uiStateSiswa.detailSiswa.toDataSiswa()
                )
                if (call.isSuccessful) {
                    println("Update Sukses:${call.message()}")
                } else {
                    println("Update Error:${call.errorBody()}")
                }
            } catch (e: Exception) {
                println("Update Gagal:${e.localizedMessage}")
            }
        }
    }
}