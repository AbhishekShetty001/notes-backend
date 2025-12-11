package com.example.Notes.app.service;



import com.example.Notes.app.dto.NotesDto;
import com.example.Notes.app.model.Notes;

import java.util.List;

public interface NotesService {
    Notes createNote(NotesDto dto);
    Notes updateNote(Long id, NotesDto dto);
    void deleteNote(Long id);
    List<Notes> getAllNotes();
    Notes getNoteById(Long id);

    // Share link
    String generateShareLink(Long id);
    Notes getNoteByShareId(String shareId);
}