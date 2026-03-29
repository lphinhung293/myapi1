package yoot.myapi1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import yoot.myapi1.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Integer> {
}
