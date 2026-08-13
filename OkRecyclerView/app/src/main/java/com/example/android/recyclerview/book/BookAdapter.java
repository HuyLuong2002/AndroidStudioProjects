package com.example.android.recyclerview.book;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.android.recyclerview.R;

import java.util.LinkedList;

public class BookAdapter extends RecyclerView.Adapter<BookViewHolder> {
    private LinkedList<Book> data;
    private LayoutInflater minflater;

    public BookAdapter(Context context, LinkedList<Book> data){
        this.data = data;

        this.minflater = LayoutInflater.from(context);
    }

    @Override
    public BookViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View itemView = minflater.inflate(
                R.layout.book_list_item, parent, false);

        return new BookViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(BookViewHolder holder, int position) {
        Book book = data.get(position);

        holder.updateUI(book);
    }

    @Override
    public int getItemCount() {
        return this.data.size();
    }
}
