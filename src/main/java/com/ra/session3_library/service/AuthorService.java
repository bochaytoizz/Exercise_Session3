package com.ra.session3_library.service;

import com.ra.session3_library.model.Author;
import com.ra.session3_library.repository.AuthorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorService {

    private final AuthorRepository authorRepository;


    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    public List<Author> getAllAuthors() {
        return authorRepository.finAll();
    }

    public Author createrAuthor(Author author) {
        authorRepository.save(author);

        return author;
    }

    public Author getAuthorById(int id) {
        return authorRepository.findById(id);
    }

    public  Author updateAuthor(int id , Author request) {

        // Bước 1: Tìm tác giả cũ theo ID
        Author existingAuthor = authorRepository.findById(id);

        // Bước 2: Kiểm tra xem có tìm thấy hay không
        if (existingAuthor == null) {
            return null;
        }

        // Bước 3: Cập nhật thông tin mới
        existingAuthor.setName((request.getName()));
        existingAuthor.setEmail((request.getEmail()));

        // Bước 4: Trả về đối tượng sau khi cập nhật
        return existingAuthor;
    }
}

