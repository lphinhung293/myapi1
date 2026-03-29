package yoot.myapi1.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Set;

@Entity
@Data
public class Blog {
 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(columnDefinition = "varchar(200)",nullable = false)
    private String title;
    @Column(columnDefinition = "varchar(200)")
    private String slug;
    //@Column(columnDefinition = "varchar(200)")
    private String summary;
    private String content;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private BlogStatus status;
//    public int author_id;
//    public int category_id;
    @Column(name="published_at")
    private LocalDateTime publishedAt;
    @Column(name="craeted_at")
    private LocalDateTime createdAt;
    @Column(name="updated_at")
    private LocalDateTime updatedAt;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;//sẽ sinh ra category_id trong databbase

    @ManyToMany
    @JoinTable(name="blog_tags", joinColumns = {@JoinColumn(name="blog_id")},
                                inverseJoinColumns = {@JoinColumn(name="tag_id")})
    private Set<Tag> tags;
}
