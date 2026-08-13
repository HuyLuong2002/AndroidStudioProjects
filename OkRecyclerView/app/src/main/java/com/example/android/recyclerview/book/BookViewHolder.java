package com.example.android.recyclerview.book;

import androidx.recyclerview.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import com.example.android.recyclerview.R;

public class BookViewHolder extends RecyclerView.ViewHolder {
    private TextView textViewTitle;
    private TextView textViewAuthor;

    public BookViewHolder(View itemView) {
        super(itemView);

        this.textViewTitle = itemView.findViewById(R.id.textView_Title);
        this.textViewAuthor = itemView.findViewById(R.id.textView_Author);

        this.textViewTitle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(view.getContext(), textViewTitle.getText().toString(), Toast.LENGTH_LONG).show();
            }
        });


    }

    public void updateUI(Book book){
        this.textViewTitle.setText(book.getTitle());
        this.textViewAuthor.setText(book.getAuthor());
    }
}
