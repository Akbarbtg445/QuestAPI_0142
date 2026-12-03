package com.example.pam11.viewmodel

class EditViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoryDataSiswa: RepositoryDataSiswa
) : ViewModel() {

    var uiStateSiswa by mutableStateOf(UIStateSiswa())
        private set

    private val idSiswa: Int = checkNotNull(savedStateHandle[DestinasiDetail.itemIdArg])

    init {
        viewModelScope.launch {
            uiStateSiswa = repositoryDataSiswa.getSatuSiswa(idSiswa)
                .toUIStateSiswa(isEntryValid = true)
        }
    }

    fun updateUIState(detailSiswa: DetailSiswa) {
        uiStateSiswa =
            UIStateSiswa(detailSiswa = detailSiswa, isEntryValid = validasiInput(uiState = detailSiswa))
    }
    private fun validasiInput(uiState: DetailSiswa=uiStateSiswa.detailSiswa): Boolean {
        return with (receiver = uiState) {
            nama.isNotBlank()&& alamat.isNotBlank() && telpon.isNotBlank()
        }
    }
    suspend fun editSatuSiswa(){
        if (validasiInput(uiStateSiswa:detailsiswa)){
    val call: Response<Void> = repositoryDataSiswa.editSatuSiswa(idSiswa,dataSiswa=uiStateSiswa.detailSiswa.toDataSiswa())
            if (call.isSuccesful){
                println("Update Sukses:${call.message()}")
            }else{
                println("Update Eroor:${call.errorBody()}")
            }
        }
    }
}