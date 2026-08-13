package tdtu.lab.sqlitedemo.dao;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import java.util.ArrayList;
import java.util.List;

import tdtu.lab.sqlitedemo.model.Note;

public class NoteDAO
        implements INoteDAO {
    private static final String TAG = "SQLite";
    // Table name: Note.
    public static final String TABLE_NOTE = "Note";
    public static final String COLUMN_NOTE_ID ="Note_Id";
    public static final String COLUMN_NOTE_TITLE ="Note_Title";
    public static final String COLUMN_NOTE_CONTENT = "Note_Content";

    private NoteSQLiteDB noteSQLiteDB;
    public NoteDAO(NoteSQLiteDB noteSQLiteDB)  {
        this.noteSQLiteDB = noteSQLiteDB;
    }

    //CREATE
    public void addNote(Note note) {
        Log.i(TAG, "MyDatabaseHelper.addNote ... " + note.getNoteTitle());

        //OPEN DATABASE
        SQLiteDatabase db = noteSQLiteDB.getWritableDatabase();

        //PROCESS DATA
        ContentValues values = new ContentValues();//MAP
        values.put(COLUMN_NOTE_TITLE, note.getNoteTitle());
        values.put(COLUMN_NOTE_CONTENT, note.getNoteContent());

        // Inserting Row
        db.insert(TABLE_NOTE, null, values);

        // Closing database connection
        db.close();
    }
    public void addNotes(List<Note> notes){
        //...
    }

    //READ Node from Node_ID
    public Note getNote(int id) {
        Log.i(TAG, "MyDatabaseHelper.getNote ... " + id);

        SQLiteDatabase db = noteSQLiteDB.getReadableDatabase();

        Cursor cursor = db.query(TABLE_NOTE,
                new String[]{ COLUMN_NOTE_ID,
                        COLUMN_NOTE_TITLE,
                        COLUMN_NOTE_CONTENT },
                COLUMN_NOTE_ID + "=?",
                new String[] { String.valueOf(id) },
                null,
                null,
                null,
                null);

        if (cursor != null)
            cursor.moveToFirst();

        Note note = new Note(
                Integer.parseInt(cursor.getString(0)),
                cursor.getString(1),
                cursor.getString(2));

        db.close();

        return note;
    }

    //READ ALL
    public List<Note> getAllNotes() {
        Log.i(TAG, "MyDatabaseHelper.getAllNotes ... " );

        List<Note> noteList = new ArrayList<Note>();

        String selectQuery = "SELECT * FROM " + TABLE_NOTE;

        //SQLiteDatabase db = this.getWritableDatabase();
        SQLiteDatabase db = noteSQLiteDB.getReadableDatabase();

        Cursor cursor = db.rawQuery(selectQuery, null);

        // looping through all rows and adding to list
        if (cursor.moveToFirst()) {
            do {
                Note note = new Note();
                note.setNoteId(Integer.parseInt(cursor.getString(0)));
                note.setNoteTitle(cursor.getString(1));
                note.setNoteContent(cursor.getString(2));
                // Adding note to list
                noteList.add(note);
            } while (cursor.moveToNext());
        }

        db.close();
        return noteList;
    }


    //COUNT
    public int getNotesCount() {
        Log.i(TAG, "MyDatabaseHelper.getNotesCount ... " );

        //Open READABLE
        SQLiteDatabase db = noteSQLiteDB.getReadableDatabase();

        //PROCESSING SQL
        String countQuery = "SELECT * FROM " + TABLE_NOTE;

        Cursor cursor = db.rawQuery(countQuery, null);
        int count = cursor.getCount();
        cursor.close();

        //Close DATABASE
        db.close();

        return count;
    }





    //UDPATE
    public int updateNote(Note note) {
        Log.i(TAG, "MyDatabaseHelper.updateNote ... "  + note.getNoteTitle());

        SQLiteDatabase db = noteSQLiteDB.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(COLUMN_NOTE_TITLE, note.getNoteTitle());
        values.put(COLUMN_NOTE_CONTENT, note.getNoteContent());

        // updating row
        int ret = db.update(TABLE_NOTE,
                values, COLUMN_NOTE_ID + " = ?",
                new String[]{String.valueOf(note.getNoteId())});

        db.close();

        return ret;
    }

    //DELETE
    public void deleteNote(Note note) {
        Log.i(TAG, "MyDatabaseHelper.updateNote ... " + note.getNoteTitle() );
        //Open DB READABLE | WRITABLE
        SQLiteDatabase db = noteSQLiteDB.getWritableDatabase();

        //PROCESSING ON DB BY QUERY, SQL
        db.delete(TABLE_NOTE, COLUMN_NOTE_ID + " = ?",
                new String[] { String.valueOf(note.getNoteId()) });

        //Close DB
        db.close();
    }


    // If Note table has no data
    // default, Insert 2 records.
    public void createDefaultNotesIfNeed()  {
        int count = this.getNotesCount();
        if(count ==0 ) {
            Note note1 = new Note("Firstly see Android ListView",
                    "See Android ListView Example in o7planning.org");
            Note note2 = new Note("Learning Android SQLite",
                    "See Android SQLite Example in o7planning.org");
            this.addNote(note1);
            this.addNote(note2);
        }
    }
}
