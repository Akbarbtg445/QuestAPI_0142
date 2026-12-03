package com.example.pam11.apiservice

import com.example.pam11.modeldata.DataSiswa
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query
import retrofit2.http.PUT
import retrofit2.http.DELETE

interface ServiceApiSiswa {
    @GET("bacaTeman.php")
    suspend fun getSiswa(): List<DataSiswa>

    @POST("insertTM.php")
    suspend fun postSiswa(@Body dataSiswa: DataSiswa): retrofit2.Response<Void>

    @PUT ("editTM.php/{id}")
    suspend fun editSatuSiswa(@Query(value="id") id: Int,@Body dataSiswa: DataSiswa): retrofit2.Response<Void>

    @DELETE ("deleteTM.php/{id}")
    suspend fun hapusSatuSiswa(@Query(value = "id")id: Int):retrofit2.Response<Void>
}