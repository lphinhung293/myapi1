package yoot.myapi1.dto.response;

import lombok.Getter;

@Getter
public class UserSummaryResponse {
    private final Integer Id;
    private final String username;
    private final String email;
    private final String fullName;
    private final String role;

    public UserSummaryResponse(Integer id, String username, String email, String fullName, String role) {
        Id = id;
        this.username = username;
        this.email = email;
        this.fullName = fullName;
        this.role = role;
    }
}
