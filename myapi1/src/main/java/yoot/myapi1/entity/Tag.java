package yoot.myapi1.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Set;
@Entity
@Data
public class Tag {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(unique = true, columnDefinition = "varchar(50)")
    private String name;
    @Column(columnDefinition = "varchar(50)")
    private String slug;
    @ManyToMany(mappedBy = "tags")
    private Set<Blog>  blogs;

}
