package com.example.bai2;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Url;

public interface VNExpressAPI {
    @GET
    Call<RSSFeed> getRSSFeed(@Url String url);
}
