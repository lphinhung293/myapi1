package yoot.myapi1.dto.request;

import lombok.Data;

import java.time.LocalDateTime;
@Data
public class CreateBlogRequest {
    private String title;
    private String summary;
    private String content;
    private LocalDateTime publishedAt;
}
