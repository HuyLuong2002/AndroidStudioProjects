package com.example.android.recyclerview.book;

import com.example.android.recyclerview.book.Book;

import java.util.LinkedList;

public class BookRepository {
    public static LinkedList<Book> getBooks(){
        LinkedList<Book> books = new LinkedList<Book>();

        for(int i = 0; i < 20; i++){
            books.add(new Book(i, "Title " + i, "Author " + i));
        }

        return books;
    }
}
