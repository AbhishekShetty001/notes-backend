package com.example.Notes.app.repository;


import com.example.Notes.app.model.Notes;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface NotesRepository extends JpaRepository<Notes, Long> {
    Optional<Notes> findByShareId(String shareId);
}