package com.example.Notes.app.controller;

import com.example.Notes.app.model.Notes;
import com.example.Notes.app.service.NotesService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/public")
@CrossOrigin("*")
@RequiredArgsConstructor
public class PublicController {

    private final NotesService service;

    @GetMapping("/{shareId}")
    public Notes getPublicNote(@PathVariable String shareId) {
        return service.getNoteByShareId(shareId);
    }
}
