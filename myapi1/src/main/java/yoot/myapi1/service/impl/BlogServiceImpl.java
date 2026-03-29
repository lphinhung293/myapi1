package yoot.myapi1.service.impl;

import org.springframework.stereotype.Service;
import yoot.myapi1.entity.Blog;
import yoot.myapi1.repository.BlogRepository;
import yoot.myapi1.service.BlogService;

import java.util.List;
import java.util.Optional;
@Service
public class BlogServiceImpl implements BlogService {
    private final BlogRepository blogRepository;

    public BlogServiceImpl(BlogRepository blogRepository) {
        this.blogRepository = blogRepository;
    }

    public List<Blog> findAll() {
        return blogRepository.findAll();
    }
    public Optional<Blog> findById(Integer id) {
        return blogRepository.findById(id);
    }
    public List<Blog> findByTitle(String title){
        return blogRepository.findByTitleLike(title);
    }
    public Blog save(Blog blog) {
        return blogRepository.save(blog);
    }
    public void delete(Integer id) {
        blogRepository.deleteById(id);
    }
}
