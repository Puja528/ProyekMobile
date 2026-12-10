package com.example.pujaerista_3tib.data.remote

import okhttp3.RequestBody
import retrofit2.Response
import retrofit2.http.*

interface SupabaseAPIService {

    // ==================== ENDPOINT NOTES ====================
    @GET("rest/v1/notes?select=*&order=created_at.desc")
    suspend fun getAllNotes(): Response<List<NoteDto>>

    @Headers("Prefer: return=representation")
    @POST("rest/v1/notes")
    suspend fun insertNote(@Body note: NoteDto): Response<List<NoteDto>>

    @DELETE("rest/v1/notes")
    suspend fun deleteNote(@Query("id") idFilter: String): Response<Unit>

    // ==================== ENDPOINT KOLEKSI ====================
    @GET("rest/v1/koleksi?select=*")
    suspend fun getKoleksiByUser(
        @Query("user_id") userIdFilter: String // format: "eq.1"
    ): Response<List<KoleksiDto>>

    @Headers("Prefer: return=representation,resolution=ignore-duplicates")
    @POST("rest/v1/koleksi")
    suspend fun insertKoleksi(@Body koleksi: KoleksiDto): Response<List<KoleksiDto>>

    @DELETE("rest/v1/koleksi")
    suspend fun deleteKoleksi(
        @Query("user_id") userIdFilter: String, // format: "eq.1"
        @Query("karya_id") karyaIdFilter: String // format: "eq.2"
    ): Response<Unit>

    // ==================== ENDPOINT STORAGE (GAMBAR) ====================
    @POST("storage/v1/object/karya-images/{fileName}")
    suspend fun uploadImage(
        @Path("fileName") fileName: String,
        @Header("Content-Type") contentType: String = "image/jpeg",
        @Body fileBody: RequestBody
    ): Response<Unit>
}