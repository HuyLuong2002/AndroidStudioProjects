package com.example.alexr.ideamanager;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.v7.app.ActionBar;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.Toolbar;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.alexr.ideamanager.models.Book;
import com.example.alexr.ideamanager.services.BookService;
import com.example.alexr.ideamanager.services.ServiceBuilder;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class BookCreateActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_create);
        Toolbar toolbar = (Toolbar) findViewById(R.id.detail_toolbar);
        setSupportActionBar(toolbar);
        final Context mContext = this;

        // Show the Up button in the action bar.
        ActionBar actionBar = getSupportActionBar();
        if (actionBar != null) {
            actionBar.setDisplayHomeAsUpEnabled(true);
        }

        Button createBook = (Button) findViewById(R.id.book_create);
        final EditText bookName = (EditText) findViewById(R.id.book_name);
        final EditText bookDescription = (EditText) findViewById(R.id.book_description);
        final EditText bookAuthor = (EditText) findViewById(R.id.book_author);
        final EditText bookImageURL = (EditText) findViewById(R.id.book_imageURL);

        createBook.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Book newBook = new Book();
                newBook.setTitle(bookName.getText().toString());
                newBook.setDescription(bookDescription.getText().toString());
                newBook.setImageURL(bookImageURL.getText().toString());
                newBook.setAuthor(bookAuthor.getText().toString());

                BookService bookService = ServiceBuilder.buildService(BookService.class);
                Call<Book> request = bookService.createBook(newBook);

                request.enqueue(new Callback<Book>() {
                    @Override
                    public void onResponse(Call<Book> request, Response<Book> response) {
                        Intent intent = new Intent(mContext, BookListActivity.class);
                        startActivity(intent);
                    }

                    @Override
                    public void onFailure(Call<Book> request, Throwable t) {
                        Toast.makeText(mContext, "Failed to create item.", Toast.LENGTH_SHORT).show();;
                    }
                });
            }
        });
    }
}
