package yoot.myapi1.dto.request;

import lombok.Data;
import yoot.myapi1.entity.BlogStatus;

import java.time.LocalDateTime;
@Data
public class UpdateBlogRequest {
    private int id;
    private String title;
    private String slug;
    private String summary;
    private String content;
    private BlogStatus status;
    private LocalDateTime publishedAt;


}
