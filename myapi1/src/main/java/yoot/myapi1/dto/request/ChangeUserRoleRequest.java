package yoot.myapi1.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ChangeUserRoleRequest {
    @NotNull(message = "Role Nay khong duoc de trong")
    private String role;
}
