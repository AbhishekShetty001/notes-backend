package com.example.Notes.app.controller;

import com.example.Notes.app.dto.NotesDto;
import com.example.Notes.app.model.Notes;
import com.example.Notes.app.service.NotesService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notes")
@CrossOrigin("*")
@RequiredArgsConstructor
public class NotesController {

    private final NotesService service;

    @PostMapping
    public Notes create(@RequestBody NotesDto dto) {
        return service.createNote(dto);
    }

    @GetMapping
    public List<Notes> getAll() {
        return service.getAllNotes();
    }

    @GetMapping("/{id}")
    public Notes getById(@PathVariable Long id) {
        return service.getNoteById(id);
    }

    @PutMapping("/{id}")
    public Notes update(@PathVariable Long id, @RequestBody NotesDto dto) {
        return service.updateNote(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteNote(id);
    }

    // Generate share link
    @PostMapping("/{id}/share")
    public String share(@PathVariable Long id) {
        return service.generateShareLink(id);
    }
}