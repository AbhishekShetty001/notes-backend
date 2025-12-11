package com.example.Notes.app.config;


import com.example.Notes.app.model.Notes;
import com.example.Notes.app.repository.NotesRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final NotesRepository repository;

    @Override
    public void run(String... args) throws Exception {

        if (repository.count() == 0) {

            Notes n1 = new Notes();
            n1.setTitle("First Note");
            n1.setContent("This is the first sample note.");
            repository.save(n1);

            Notes n2 = new Notes();
            n2.setTitle("Second Note");
            n2.setContent("This is another note to test CRUD.");
            repository.save(n2);

            Notes n3 = new Notes();
            n3.setTitle("Public Note Example");
            n3.setContent("Generate share link for this.");
            repository.save(n3);

            System.out.println("Sample notes inserted successfully.");
        }
    }
}
