package yoot.myapi1.service;

import org.apache.coyote.BadRequestException;
import yoot.myapi1.dto.request.ChangeUserRoleRequest;
import yoot.myapi1.dto.request.LoginRequest;
import yoot.myapi1.dto.request.RegisterRequest;
import yoot.myapi1.dto.response.AuthResponse;
import yoot.myapi1.dto.response.UserProfileResponse;
import yoot.myapi1.dto.response.UserSummaryResponse;
import yoot.myapi1.exception.ResourceNotFoundException;

import java.util.List;

public interface UserService {
    void register(RegisterRequest request) throws BadRequestException;
    List<UserSummaryResponse> getAllUsers();

    UserSummaryResponse changeRole(Integer userId, ChangeUserRoleRequest request)
            throws ResourceNotFoundException;
    AuthResponse login(LoginRequest request);

    UserProfileResponse me() throws ResourceNotFoundException;
}
