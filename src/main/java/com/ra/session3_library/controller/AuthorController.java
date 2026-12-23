package com.ra.session3_library.controller;

import com.ra.session3_library.model.Author;
import com.ra.session3_library.service.AuthorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
public class AuthorController {

    private final AuthorService authorService;


    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    @GetMapping("/authors")
   public List<Author> getAllAuthors() {
        return authorService.getAllAuthors();
    }

    @PostMapping("/authors")
    public Author createrAuthor(@RequestBody Author author) {

        if (author.getId() <= 0 ) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "yêu cầu tác giả phải có ID"
            );
        }

        return authorService.createrAuthor(author);
    }

    @GetMapping("/authors/{id}")
    public ResponseEntity<?> getAuthorById(@PathVariable("id") int id) {

        Author author = authorService.getAuthorById(id);

        if (author == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Không tìm thấy tác giả với ID " + id);
        }
        return ResponseEntity.ok(author);
    }

    @PutMapping("/authors/{id}")
    public ResponseEntity<?> updateAuthor(
            @PathVariable("id") int id,
            @RequestBody Author request ) {

        // Gọi Service để cập nhât tác giả
        Author updateAuthor = authorService.updateAuthor(id, request);

        // Nếu không tìm thấy tác giả
        if (updateAuthor == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Không tìm thấy tác giả với ID " + id);
        }

        // Nếu cập nhật thành công
        return ResponseEntity.ok(updateAuthor);

    }

}
