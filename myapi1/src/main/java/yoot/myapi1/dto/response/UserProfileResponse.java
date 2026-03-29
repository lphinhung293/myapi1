package yoot.myapi1.dto.response;

public class UserProfileResponse {
    private final Integer id;
    private final String username;
    private final String email;
    private final String fullName;
    private final String role;

    public UserProfileResponse(Integer id, String username, String email, String fullName, String role) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.fullName = fullName;
        this.role = role;
    }

    public Integer getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getFullName() {
        return fullName;
    }

    public String getRole() {
        return role;
    }

}
