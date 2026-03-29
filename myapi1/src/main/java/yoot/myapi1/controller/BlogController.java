package yoot.myapi1.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import yoot.myapi1.dto.request.CreateBlogRequest;
import yoot.myapi1.dto.request.UpdateBlogRequest;
import yoot.myapi1.entity.Blog;
import yoot.myapi1.entity.BlogStatus;
import yoot.myapi1.service.BlogService;
import yoot.myapi1.service.SlugService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value="blog")
public class BlogController {
    private final BlogService blogService;
    private final SlugService slugService;

    public BlogController(BlogService blogService, SlugService slugService) {
        this.blogService = blogService;
        this.slugService = slugService;
    }

    // Gộp Get All và Search vào đây
    @GetMapping
    public ResponseEntity<List<Blog>> getBlogs(@RequestParam(required = false) String q) {
        if (q != null && !q.isEmpty()) {
            return ResponseEntity.ok(blogService.findByTitle(q));
        }
        return ResponseEntity.ok(blogService.findAll());
    }

    @GetMapping(value="{id}")
    public ResponseEntity<Blog> findBlogById(@PathVariable int id) {
        Optional<Blog> blog = blogService.findById(id);
        return blog.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Blog> createBlog(@RequestBody CreateBlogRequest blog) {
        Blog item = new Blog();
        item.setTitle(blog.getTitle());
        item.setContent(blog.getContent());
        item.setSlug(slugService.toSlug(blog.getTitle()));
        item.setStatus(BlogStatus.DRAFT);
        item.setPublishedAt(blog.getPublishedAt());
        item.setCreatedAt(LocalDateTime.now());
        item.setUpdatedAt(LocalDateTime.now());
        return ResponseEntity.ok(blogService.save(item));
    }

    @PutMapping("/{id}") // Thêm id để phân biệt
    public ResponseEntity<Blog> updateBlog(@PathVariable int id, @RequestBody UpdateBlogRequest blog) {
        // Logic update: Tìm blog theo id trước khi save
        Blog item = new Blog();
        item.setId(id); // Quan trọng: Phải có ID thì Hibernate mới hiểu là Update chứ không phải Insert mới
        item.setTitle(blog.getTitle());
        item.setContent(blog.getContent());
        item.setSlug(blog.getSlug());
        item.setStatus(BlogStatus.DRAFT);
        item.setUpdatedAt(LocalDateTime.now());
        return ResponseEntity.ok(blogService.save(item));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteBlog(@PathVariable int id) {
        blogService.delete(id);
        return ResponseEntity.ok().build();
    }
}
