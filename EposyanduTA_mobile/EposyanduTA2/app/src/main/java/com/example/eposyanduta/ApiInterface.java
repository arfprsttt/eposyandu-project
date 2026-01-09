package com.example.eposyanduta;

import com.example.eposyanduta.data.Article;
import com.example.eposyanduta.data.ChildData;
import com.example.eposyanduta.data.Kategori;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

public interface ApiInterface {

    @FormUrlEncoded
    @POST("loginUser")
    Call<ApiResponse> loginUser(
            @Field("email") String email,
            @Field("password") String password,
            @Field("remember_token") String remember
    );

    @FormUrlEncoded
    @POST("registerUser")
    Call<ApiResponse> registerUser(
            @Field("nama_user") String nama_user,
            @Field("email") String email,
            @Field("password") String password,
            @Field("tanggal_lahir") String tanggal_lahir,
            @Field("hp") String no_hp,
            @Field("pekerjaan") String pekerjaan,
            @Field("alamat") String alamat
    );

    @POST("getUser")
    Call<ApiResponse> getUser(@Header("Authorization") String authToken);

    @FormUrlEncoded
    @POST("updateUser")
    Call<ApiResponse> updateUser(
            @Header("Authorization") String token,
            @Field("nama_user") String namaUser,
            @Field("tanggal_lahir") String tanggalLahir,
            @Field("hp") String noHp,
            @Field("pekerjaan") String pekerjaan,
            @Field("alamat") String alamat
    );

    @FormUrlEncoded
    @POST("insertChild")
    Call<ApiResponse> insertChild(
            @Header("Authorization") String authToken,
            @Field("nama_anak") String namaAnak,
            @Field("tempat_lahir") String tempatLahir,
            @Field("tanggal_lahir") String tanggalLahir,
            @Field("jenis_kelamin") String jenisKelamin
    );

    @PUT("child/{id}")
    Call<ApiResponse> updateChild(
            @Path("id") int childId,
            @Header("Authorization") String authToken,
            @Body ChildData childData
    );

    @DELETE("child/{id}")
    Call<ApiResponse> deleteChild(
            @Path("id") int childId,
            @Header("Authorization") String authToken
    );

    @GET("fetchChildrenByUser")
    Call<ApiResponse> fetchChildrenByUser(
            @Header("Authorization") String authToken
    );

    @FormUrlEncoded
    @POST("fetchUserIdByEmail")
    Call<ApiResponse> fetchUserIdByEmail(
            @Field("email") String email
    );

    @GET("fetchDevelopmentByChild/{anakId}")
    Call<ApiResponse> fetchDevelopmentByChild(
            @Header("Authorization") String authToken,
            @Path("anakId") int anakId
    );

    @GET("jadwals/latest")
    Call<ApiResponse> getJadwal(
            @Header("Authorization") String authToken
    );

    @GET("artikel")
    Call<List<Article>> getAllArticles(@Header("Authorization") String authToken);

    @GET("kategori/{id}/artikel")
    Call<List<Article>> getArticlesByCategory(
            @Path("id") int kategoriId, @Header("Authorization") String authToken
    );

    @GET("artikel/{id}")
    Call<Article> getArticleDetails(@Header("Authorization") String authToken,
                                 @Path("id") int artikelId);

    @GET("kategori")
    Call<List<Kategori>> getCategories(@Header("Authorization") String authToken);

    @GET("catatan/{anakId}")
    Call<ApiResponse> getCatatanByAnak(
            @Path("anakId") int anakId,
            @Header("Authorization") String authToken
    );

    @FormUrlEncoded
    @POST("insertCatatan")
    Call<ApiResponse> createCatatan(
            @Header("Authorization") String authToken,
            @Field("anaks_id") int anakId,
            @Field("tanggal_catatan") String tanggalCatatan,
            @Field("catatan") String catatan
    );

    @FormUrlEncoded
    @PUT("updateCatatan/{id}")
    Call<ApiResponse> updateCatatan(
            @Header("Authorization") String authToken,
            @Path("id") int Id,
            @Field("tanggal_catatan") String tanggalCatatan,
            @Field("catatan") String catatan
    );

    @DELETE("catatan/{id}")
    Call<ApiResponse> deleteCatatan(
            @Path("id") int id,
            @Header("Authorization") String authToken);

}
