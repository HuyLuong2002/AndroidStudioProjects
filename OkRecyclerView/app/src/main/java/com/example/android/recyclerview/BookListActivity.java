package com.example.android.recyclerview;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.android.recyclerview.book.BookAdapter;
import com.example.android.recyclerview.book.BookRepository;

public class BookListActivity extends AppCompatActivity {
    private RecyclerView recyclerViewBookList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_list);

        this.recyclerViewBookList = findViewById(R.id.recyclerView_BookList);

        BookAdapter adapter = new BookAdapter(this, BookRepository.getBooks());
        this.recyclerViewBookList.setAdapter(adapter);
        this.recyclerViewBookList.setLayoutManager(new LinearLayoutManager(this));
    }
}