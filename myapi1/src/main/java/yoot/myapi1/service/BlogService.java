package yoot.myapi1.service;

import org.springframework.stereotype.Service;
import yoot.myapi1.entity.Blog;

import java.util.List;
import java.util.Optional;

@Service
public interface BlogService {
    List<Blog> findAll();
    Optional<Blog> findById(Integer id);
    Blog save(Blog blog);
    List<Blog> findByTitle(String title);
    void delete(Integer id);
}
