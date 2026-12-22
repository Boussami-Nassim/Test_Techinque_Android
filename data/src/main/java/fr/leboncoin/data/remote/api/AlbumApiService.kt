package fr.leboncoin.data.remote.api

import fr.leboncoin.data.remote.model.AlbumDto
import retrofit2.http.GET

interface AlbumApiService {
    @GET("android-technical-test/technical-test.json")
    suspend fun getAlbums(): List<AlbumDto>
}
