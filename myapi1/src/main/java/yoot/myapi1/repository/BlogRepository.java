package yoot.myapi1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import yoot.myapi1.entity.Blog;
import yoot.myapi1.entity.BlogStatus;

import java.util.List;

public interface BlogRepository extends JpaRepository<Blog, Integer> {
    List<Blog> findByTitleLike(String title);
}
//    @Query("SELECT o from Blog o where o.title = :title")
//    List<Blog> findByTitle(@Param("title") String title);
//
//    @Query("SELECT o from Blog o where o.title LIKE :title")
//    List<Blog> findByTitleLike(String title);
//
//    @Query("SELECT o from Blog o where o.title LIKE :title and o.category.name LIKE :name")
//    List<Blog> findByTitleAndCategory_Name(@Param("title") String title,
//                                           @Param("name") String name);
//}
