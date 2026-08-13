package com.example.alexr.ideamanager;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.support.design.widget.CollapsingToolbarLayout;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.alexr.ideamanager.models.Book;
import com.example.alexr.ideamanager.services.BookService;
import com.example.alexr.ideamanager.services.ServiceBuilder;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class BookDetailFragment extends Fragment {

    public static final String ARG_ITEM_ID = "item_id";

    private Book mItem;

    public BookDetailFragment() {
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        final View rootView = inflater.inflate(R.layout.idea_detail, container, false);

        final Context context = getContext();

        Button updateBook = (Button) rootView.findViewById(R.id.book_update);
        Button deleteBook = (Button) rootView.findViewById(R.id.book_delete);

        final EditText bookName = (EditText) rootView.findViewById(R.id.book_name);
        final EditText bookDescription = (EditText) rootView.findViewById(R.id.book_description);
        final EditText bookImageURL = (EditText) rootView.findViewById(R.id.book_imageURL);
        final EditText bookAuthor = (EditText) rootView.findViewById(R.id.book_author);

        if (getArguments().containsKey(ARG_ITEM_ID)) {
            Activity activity = this.getActivity();
            final CollapsingToolbarLayout appBarLayout = (CollapsingToolbarLayout) activity.findViewById(R.id.toolbar_layout);

            BookService bookService = ServiceBuilder.buildService(BookService.class);
            Call<Book> request = bookService.getBook(getArguments().getInt(ARG_ITEM_ID));

            request.enqueue(new Callback<Book>() {
                @Override
                public void onResponse(Call<Book> request, Response<Book> response) {
                    mItem = response.body();

                    bookName.setText(mItem.getTitle());
                    bookDescription.setText(mItem.getDescription());
                    bookAuthor.setText(mItem.getAuthor());
                    bookImageURL.setText(mItem.getImageURL());

                    if (appBarLayout != null) { appBarLayout.setTitle(mItem.getTitle()); }
                }

                @Override
                public void onFailure(Call<Book> request, Throwable t) {
                    Toast.makeText(context, "Failed to retrieve item.", Toast.LENGTH_SHORT).show();;
                }
            });
        }

        updateBook.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                BookService bookService = ServiceBuilder.buildService(BookService.class);
                Call<Book> request = bookService.updateBook(
                        getArguments().getInt(ARG_ITEM_ID),
                        bookName.getText().toString(),
                        bookDescription.getText().toString(),
                        bookImageURL.getText().toString(),
                        bookAuthor.getText().toString()
                );

                request.enqueue(new Callback<Book>() {
                    @Override
                    public void onResponse(Call<Book> request, Response<Book> response) {
                        Intent intent = new Intent(context, BookListActivity.class);
                        startActivity(intent);
                    }

                    @Override
                    public void onFailure(Call<Book> request, Throwable t) {
                        Toast.makeText(context, "Failed to retrieve item.", Toast.LENGTH_SHORT).show();;
                    }
                });
            }
        });

        deleteBook.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                BookService bookService = ServiceBuilder.buildService(BookService.class);
                Call<Void> deleteRequest = bookService.deleteBook(getArguments().getInt(ARG_ITEM_ID));

                deleteRequest.enqueue(new Callback<Void>() {
                    @Override
                    public void onResponse(Call<Void> request, Response<Void> response) {
                        Intent intent = new Intent(context, BookListActivity.class);
                        startActivity(intent);
                    }

                    @Override
                    public void onFailure(Call<Void> request, Throwable t) {
                        Toast.makeText(context, "Failed to delete item.", Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });

        return rootView;
    }
}
