package com.example.Notes.app.service;


import com.example.Notes.app.dto.NotesDto;
import com.example.Notes.app.model.Notes;
import com.example.Notes.app.repository.NotesRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class NotesServiceImpl implements NotesService {

    private final NotesRepository repo;

    @Override
    public Notes createNote(NotesDto dto) {
        Notes note = new Notes();
        note.setTitle(dto.getTitle());
        note.setContent(dto.getContent());
        return repo.save(note);
    }

    @Override
    public Notes updateNote(Long id, NotesDto dto) {
        Notes note = repo.findById(id).orElseThrow(
                () -> new RuntimeException("Note not found")
        );

        note.setTitle(dto.getTitle());
        note.setContent(dto.getContent());

        return repo.save(note);
    }

    @Override
    public void deleteNote(Long id) {
        repo.deleteById(id);
    }

    @Override
    public List<Notes> getAllNotes() {
        return repo.findAll();
    }

    @Override
    public Notes getNoteById(Long id) {
        return repo.findById(id).orElseThrow(
                () -> new RuntimeException("Note not found")
        );
    }

    @Override
    public String generateShareLink(Long id) {
        Notes note = repo.findById(id).orElseThrow(
                () -> new RuntimeException("Note not found")
        );

        // generate a unique shareId
        String shareId = UUID.randomUUID().toString();
        note.setShareId(shareId);

        repo.save(note);

        return shareId;
    }

    @Override
    public Notes getNoteByShareId(String shareId) {
        return repo.findByShareId(shareId).orElseThrow(
                () -> new RuntimeException("Invalid share link")
        );
    }
}