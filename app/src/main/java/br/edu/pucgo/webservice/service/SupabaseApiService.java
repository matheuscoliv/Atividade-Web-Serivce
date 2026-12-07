package br.edu.pucgo.webservice.service;

import java.util.List;
import java.util.Map;

import br.edu.pucgo.webservice.model.Contato;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.PATCH;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface SupabaseApiService {

    // CREATE
    @POST("agenda")
    Call<Void> inserirContato(@Body Contato contato,
                              @Header("Prefer") String prefer);

    // READ: todos
    @GET("agenda")
    Call<List<Contato>> buscarContatos(@Query("select") String select,
                                       @Query("order") String order);

    // READ: por id (filtroId = "eq.5")
    @GET("agenda")
    Call<List<Contato>> buscarPorId(@Query("id") String filtroId,
                                    @Query("select") String select);

    // UPDATE (filtroId = "eq.5")
    @PATCH("agenda")
    Call<List<Contato>> atualizarContato(@Query("id") String filtroId,
                                         @Body Map<String, String> campos,
                                         @Header("Prefer") String prefer);

    // DELETE (filtroId = "eq.5")
    @DELETE("agenda")
    Call<List<Contato>> removerContato(@Query("id") String filtroId,
                                       @Header("Prefer") String prefer);
}