package yoot.myapi1.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import yoot.myapi1.entity.Category;
import yoot.myapi1.service.CategoryService;

import java.util.List;

@RestController
@RequestMapping(value = "categories")
public class CategoryController {
    public final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping
    public ResponseEntity<List<Category>> findAll() {
        return ResponseEntity.ok(categoryService.findAll());
    }
    @GetMapping("{id}")
    public ResponseEntity <Category> findById(@PathVariable("id") Integer id) {
        if (categoryService.findById(id).isPresent()){
            return ResponseEntity.ok(categoryService.findById(id).get());
        }else{
            return ResponseEntity.notFound().build();
        }

    }
    @PostMapping
    public ResponseEntity <Category> save(@RequestBody Category category) {
        return ResponseEntity.ok(categoryService.save(category));
    }
    @DeleteMapping ("{id}")
    public ResponseEntity delete(@PathVariable Integer id) {
        categoryService.deleteById(id);
        return ResponseEntity.ok().build();
    }

}
