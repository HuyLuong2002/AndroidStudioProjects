package com.example.alexr.ideamanager.helpers;

import com.example.alexr.ideamanager.models.Book;

import java.util.ArrayList;
import java.util.List;

public class SampleContent {

    public static final List<Book> BOOKS = new ArrayList<Book>();

    private static int COUNT = 5;

    static {
        // Add some sample items.
        Book newBook1 = new Book();
        newBook1.setId(1);
        newBook1.setTitle("New issue tracking system");
        newBook1.setImageURL("Idea Stage");
        newBook1.setDescription("Lorem ipsum dolor sit amet, consectetur adipiscing elit. Fusce accumsan quis justo quis hendrerit. Curabitur a ante neque. Fusce nec mauris sodales, auctor sem at, luctus eros. Praesent aliquam nibh neque. Duis ut suscipit justo, id consectetur orci. Curabitur ultricies nunc eu enim dignissim, sed laoreet odio blandit.");
        newBook1.setAuthor("Bob");
        BOOKS.add(newBook1);

        Book newBook2 = new Book();
        newBook2.setId(2);
        newBook2.setTitle("Revamp Build Scripts");
        newBook2.setImageURL("Started");
        newBook2.setDescription("Lorem ipsum dolor sit amet, consectetur adipiscing elit. Fusce accumsan quis justo quis hendrerit. Curabitur a ante neque. Fusce nec mauris sodales, auctor sem at, luctus eros. Praesent aliquam nibh neque. Duis ut suscipit justo, id consectetur orci. Curabitur ultricies nunc eu enim dignissim, sed laoreet odio blandit.");
        newBook2.setAuthor("Jim");
        BOOKS.add(newBook2);

        Book newBook3 = new Book();
        newBook3.setId(3);
        newBook3.setTitle("New phone triage");
        newBook3.setImageURL("Mind Mapped");
        newBook3.setDescription("Lorem ipsum dolor sit amet, consectetur adipiscing elit. Fusce accumsan quis justo quis hendrerit. Curabitur a ante neque. Fusce nec mauris sodales, auctor sem at, luctus eros. Praesent aliquam nibh neque. Duis ut suscipit justo, id consectetur orci. Curabitur ultricies nunc eu enim dignissim, sed laoreet odio blandit.");
        newBook3.setAuthor("Phil");
        BOOKS.add(newBook3);

        Book newBook4 = new Book();
        newBook4.setId(4);
        newBook4.setTitle("Implement containerization");
        newBook4.setImageURL("POC");
        newBook4.setDescription("Lorem ipsum dolor sit amet, consectetur adipiscing elit. Fusce accumsan quis justo quis hendrerit. Curabitur a ante neque. Fusce nec mauris sodales, auctor sem at, luctus eros. Praesent aliquam nibh neque. Duis ut suscipit justo, id consectetur orci. Curabitur ultricies nunc eu enim dignissim, sed laoreet odio blandit.");
        newBook4.setAuthor("Joel");
        BOOKS.add(newBook4);

        Book newBook5 = new Book();
        newBook5.setId(5);
        newBook5.setTitle("Migrate to oauth accounts");
        newBook5.setImageURL("Exploratory");
        newBook5.setDescription("Lorem ipsum dolor sit amet, consectetur adipiscing elit. Fusce accumsan quis justo quis hendrerit. Curabitur a ante neque. Fusce nec mauris sodales, auctor sem at, luctus eros. Praesent aliquam nibh neque. Duis ut suscipit justo, id consectetur orci. Curabitur ultricies nunc eu enim dignissim, sed laoreet odio blandit.");
        newBook5.setAuthor("Jake");
        BOOKS.add(newBook5);

    }

    public static void createBook(Book item) {
        item.setId(COUNT);
        BOOKS.add(item);
        COUNT += 1;
    }

    public static Book getBookById(int id){
        for(int i = 0; i < BOOKS.size(); i++){
            if(BOOKS.get(i).getId() == id){
                return BOOKS.get(i);
            }
        }

        return null;
    }

    public static void deleteBook(int id){
        Book bookToRemove = null;

        for(int i = 0; i < BOOKS.size(); i++){
            if(BOOKS.get(i).getId() == id){
                bookToRemove = BOOKS.get(i);
            }
        }

        if(bookToRemove != null){
            BOOKS.remove(bookToRemove);
        }
    }

    public static void updateBook(Book book){
        for(int i = 0; i < BOOKS.size(); i++){
            if(BOOKS.get(i).getId() == book.getId()){
                Book bookToUpdate = BOOKS.get(i);

                bookToUpdate.setTitle(book.getTitle());
                bookToUpdate.setDescription(book.getDescription());
                bookToUpdate.setAuthor(book.getAuthor());
                bookToUpdate.setImageURL(book.getImageURL());
            }
        }
    }
}
