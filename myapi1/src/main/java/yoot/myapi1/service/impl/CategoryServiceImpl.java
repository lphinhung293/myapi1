package yoot.myapi1.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import yoot.myapi1.entity.Category;
import yoot.myapi1.repository.CategoryRepository;
import yoot.myapi1.service.CategoryService;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryServiceImpl implements CategoryService {
    //@Autowired
    private  final CategoryRepository categoryRepository;
    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }
    public List<Category> findAll() {
        return categoryRepository.findAll();
    }
    public Optional<Category> findById(Integer id) {
        return categoryRepository.findById(id);
    }

    public Category save(Category category) {
        return categoryRepository.save(category);
    }
    public void deleteById(Integer id) {
        categoryRepository.deleteById(id);
    }
}
//@Component,
//@Service
//@Repository
//dùng để đánh dấu các lớp để Spring biết được và tự động phát hiện (Component Scanning), khởi tạo và quản lý chúng như các Bean trong Spring Container (IoC Container).