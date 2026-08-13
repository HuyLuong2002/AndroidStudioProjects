package com.example.alexr.ideamanager.services;


import com.example.alexr.ideamanager.models.Book;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

public interface BookService {
    @GET("books")
    Call<List<Book>> getBooks();

    @GET("books/{id}")
    Call<Book> getBook(@Path("id") int id);

    @POST("books")
    Call<Book> createBook(@Body Book newBook);

    @FormUrlEncoded
    @PUT("books/{id}")
    Call<Book> updateBook(
            @Path("id") int id,
            @Field("title") String title,
            @Field("description") String description,
            @Field("imageURL") String imageURL,
            @Field("author") String author
    );

    @DELETE("books/{id}")
    Call<Void> deleteBook(@Path("id") int id);
}
