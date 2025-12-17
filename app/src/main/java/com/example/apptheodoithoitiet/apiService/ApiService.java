package com.example.apptheodoithoitiet.apiService;

import com.example.apptheodoithoitiet.Model.baidang;
import com.example.apptheodoithoitiet.Model.changePassModel;
import com.example.apptheodoithoitiet.Model.chat;
import com.example.apptheodoithoitiet.Model.comment;
import com.example.apptheodoithoitiet.Model.forecastdayModel;
import com.example.apptheodoithoitiet.Model.message;
import com.example.apptheodoithoitiet.Model.pastHoursWeather;
import com.example.apptheodoithoitiet.Model.postBaiDangModel;
import com.example.apptheodoithoitiet.Model.requestLogin;
import com.example.apptheodoithoitiet.Model.requestResgister;
import com.example.apptheodoithoitiet.Model.responseLogin;
import com.example.apptheodoithoitiet.Model.responseMessage;
import com.example.apptheodoithoitiet.Model.updateInfModel;
import com.example.apptheodoithoitiet.Model.urlUploadImage;
import com.example.apptheodoithoitiet.Model.weatherTodayModel;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.File;
import java.util.List;
import java.util.concurrent.TimeUnit;

import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import retrofit2.Call;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Query;

public interface ApiService {
    // Cấu hình Gson để định dạng ngày giờ
    Gson gson = new GsonBuilder()
            .setDateFormat("yyyy-MM-dd HH:mm:ss")
            .setLenient()
            .create();
    OkHttpClient okHttpClient = new OkHttpClient.Builder()
            .connectTimeout(60, TimeUnit.SECONDS) // chờ kết nối
            .readTimeout(60, TimeUnit.SECONDS)    // chờ đọc dữ liệu
            .writeTimeout(60, TimeUnit.SECONDS)   // chờ ghi dữ liệu
            .build();
    // Tạo Retrofit instance
    ApiService apiService = new Retrofit.Builder()
            .baseUrl("http://192.168.1.10:5149/api/Home/")
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create(gson))
            .build()
            .create(ApiService.class);

    @POST("UploadImageToCloud")
    Call<urlUploadImage> UploadImageToCloud(@Body MultipartBody file) ;

    @POST("sendCodeEmail")
    Call<String> sendCodeEmail(@Query("email") String email) ;

    @POST("resgister")
    Call<responseMessage> resgister(@Body requestResgister rs) ;

    @POST("login")
    Call<responseLogin> login(@Body requestLogin lg) ;
    @POST("updateInf")
    Call<responseMessage> updateInf(@Body updateInfModel newinf) ;

    @POST("changePass")
    Call<responseMessage> changePass(@Body changePassModel newinf) ;

    @GET("getWeatherToday")
    Call<weatherTodayModel> getWeatherToday() ;
    @GET("Get5DayForecast")
    Call<List<forecastdayModel>> Get5DayForecast() ;
    @GET("GetPast24Hours")
    Call<List<pastHoursWeather>> GetPast24Hours() ;

    @GET("getBaiDang")
    Call<List<baidang>> getBaiDang(@Query("sdt") String sdt) ;
    @POST("postBaiDang")
    Call<String> postBaiDang(@Body postBaiDangModel bd) ;

    @PUT("putLike")
    Call<String> putLike(@Query("idbaiDang") String idbaiDang, @Query("sdt") String sdt) ;
    @PUT("putUnlike")
    Call<String> putUnlike(@Query("idbaiDang") String idbaiDang, @Query("sdt") String sdt) ;
    @PUT("putDislike")
    Call<String> putDislike(@Query("idbaiDang") String idbaiDang, @Query("sdt") String sdt) ;
    @PUT("putUndislike")
    Call<String> putUndislike(@Query("idbaiDang") String idbaiDang, @Query("sdt") String sdt) ;

    @GET("getCmt")
    Call<List<comment>> getCmt(@Query("idbd") String idbd) ;
    @POST("postCmt")
    Call<String> postCmt(@Body comment cmt) ;

    @GET("getChatList")
    Call<List<chat>> getChatList(@Query("idNguoiDung") String idNguoiDung) ;
    @GET("getHistoryChatOne")
    Call<List<message>> getHistoryChatOne(@Query("sdt") String sdt, @Query("idTinNhan") String idTinNhan) ;
    @POST("postMessageChat")
    Call<String> postMessageChat(@Query("sdt") String sdt, @Query("idtn") String idtn, @Query("noiDung") String noiDung) ;

}

