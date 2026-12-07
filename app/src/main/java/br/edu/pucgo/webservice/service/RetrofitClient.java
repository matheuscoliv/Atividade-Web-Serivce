package br.edu.pucgo.webservice.service;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitClient {
    private static final String SUPABASE_URL = "https://mqfigcdmmjjzeieetsdd.supabase.co";
    private static final String CHAVE = "sb_publishable_g8XHovXUahkJ7mHGUwKrAw_iN4C2RHr";
    private static final String BASE_URL = SUPABASE_URL + "/rest/v1/";

    private static Retrofit retrofit = null;

    public static Retrofit getClient() {
        if (retrofit == null) {
            HttpLoggingInterceptor logging = new HttpLoggingInterceptor();
            logging.setLevel(HttpLoggingInterceptor.Level.BODY);

            OkHttpClient.Builder http = new OkHttpClient.Builder();
            http.addInterceptor(chain -> {
                Request original = chain.request();
                Request request = original.newBuilder()
                        .header("apikey", CHAVE)
                        .header("Authorization", "Bearer " + CHAVE)
                        .method(original.method(), original.body())
                        .build();
                return chain.proceed(request);
            });
            http.addInterceptor(logging);

            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .client(http.build())
                    .build();
        }
        return retrofit;
    }
}