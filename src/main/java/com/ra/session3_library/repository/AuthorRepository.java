package com.ra.session3_library.repository;

import com.ra.session3_library.model.Author;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository   // chú ý cần phải thêm annotation  để thông báo cho spring biết đây là một bean thuộc tầng Repository
public class AuthorRepository {

    private List <Author> authors;

    public AuthorRepository() {

        authors = new ArrayList<>();

        authors.add(new Author(1, "Nguyen Van A", "a@gmail.com"));
        authors.add(new Author(2, "Tran Van B", "b@gmail.com"));
        authors.add(new Author(3, "Le Van C", "c@gmail.com"));

    }

    public List<Author> finAll() {

        return authors;
    }

    public  void save (Author author) {
        authors.add(author);
    }

    public Author findById(int id) {
        for (Author author : authors) {
            if (author.getId() == id) {
                return author;
            }
        }
        return null;
    }

}
