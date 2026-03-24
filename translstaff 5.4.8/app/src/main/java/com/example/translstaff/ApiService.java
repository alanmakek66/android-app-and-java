package com.example.translstaff;
import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;
public interface ApiService {

    @GET("/displayList") //
    Call<List<dictmodel>> getDict();
    @GET("/displaypaxList") //
    Call<List<dictmodel>> getDictpax();
    @GET("api/airfqa") //
    Call<List<FqaModel>> getData();

    @GET("api/allfqa") //
    Call<List<FqaModel>> getDatahk();

    @GET("api/alltrans") //
    Call<List<TranslateList>> getData2();

    @GET("api/airocp") //
    Call<List<FqaModel>> getDataocp();

    @GET("api/airtst") //
    Call<List<FqaModel>> getDatatst();

    @GET("api/aircab") //
    Call<List<FqaModel>> getDatacab();

    @GET("api/getcen") //
    Call<List<FqaModel>> getDatacen();

}
