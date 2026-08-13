package tdtu.lab.sqlitedemo.dao;

import java.util.List;

import tdtu.lab.sqlitedemo.model.Note;

public interface INoteDAO {
    public void addNote(Note note);
    public void addNotes(List<Note> notes);
    public Note getNote(int id);
    public List<Note> getAllNotes();
    public int getNotesCount();
    public int updateNote(Note note);
    public void deleteNote(Note note);
}
