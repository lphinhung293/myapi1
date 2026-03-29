package yoot.myapi1.service.impl;
import lombok.Data;
import org.apache.coyote.BadRequestException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import yoot.myapi1.dto.request.ChangeUserRoleRequest;
import yoot.myapi1.dto.request.LoginRequest;
import yoot.myapi1.dto.request.RegisterRequest;
import yoot.myapi1.dto.response.AuthResponse;
import yoot.myapi1.dto.response.UserProfileResponse;
import yoot.myapi1.dto.response.UserSummaryResponse;
import yoot.myapi1.entity.Role;
import yoot.myapi1.entity.RoleName;
import yoot.myapi1.entity.User;
import yoot.myapi1.exception.ResourceNotFoundException;
import yoot.myapi1.repository.RoleRepository;
import yoot.myapi1.repository.UserRepository;
import yoot.myapi1.service.CurrentUserService;
import yoot.myapi1.service.JwtService;
import yoot.myapi1.service.UserCustomDetailsService;
import yoot.myapi1.service.UserService;

import java.util.ArrayList;
import java.util.List;
@Service
@Data
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final UserCustomDetailsService customUserDetailsService;
    private final CurrentUserService currentUserService;


    public UserServiceImpl(UserRepository userRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder, JwtService jwtService, UserCustomDetailsService customUserDetailsService, CurrentUserService currentUserService) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.customUserDetailsService = customUserDetailsService;
        this.currentUserService = currentUserService;
    }
    private UserSummaryResponse userToUserSumary(User user) {
        return new UserSummaryResponse(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getFullName(),
                user.getRole().getName().name()
        );
    }
    public List<UserSummaryResponse> getAllUsers(){
       List<UserSummaryResponse> users = new ArrayList<>();
       for (User user : userRepository.findAll()) {
           users.add(userToUserSumary(user));
       }
       return users;
    }
    public UserSummaryResponse changeRole(Integer userId, ChangeUserRoleRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Role role = roleRepository.findByName(RoleName.valueOf(request.getRole()))
                .orElseThrow(() -> new ResourceNotFoundException("Role not found"));
        user.setRole(role);
        User saved = userRepository.save(user);
        return new UserSummaryResponse(saved.getId(), saved.getUsername(), saved.getEmail(), saved.getFullName(), saved.getRole().getName().name());
    }

    public void register(RegisterRequest request) throws BadRequestException {
        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setFullName(request.getFullName());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        // Lấy Role mặc định từ DB (Ví dụ tên Role là USER)
        Role defaultRole = roleRepository.findByName(RoleName.USER)
                .orElseThrow(() -> new RuntimeException("Error: Role is not found."));

        // GÁN ROLE CHO USER TRƯỚC KHI SAVE
        user.setRole(defaultRole);

        userRepository.save(user);
    }

    public AuthResponse login(LoginRequest request) {
        // 1. Tìm user theo username trong DB
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new BadCredentialsException("Sai tài khoản hoặc mật khẩu"));

        // 2. Kiểm tra mật khẩu người dùng gửi lên có khớp với mật khẩu đã mã hóa trong DB không
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new BadCredentialsException("Sai tài khoản hoặc mật khẩu");
        }

        // 3. Nếu khớp, lấy thông tin UserDetails và tạo JWT Token
        UserDetails userDetails = customUserDetailsService.loadUserByUsername(user.getUsername());
        String token = jwtService.generateToken(userDetails);

        return new AuthResponse(token);
    }


    public UserProfileResponse me() throws ResourceNotFoundException {
        // Lấy thông tin User đang đăng nhập hiện tại từ CurrentUserService
        User user = currentUserService.getCurrentUser();

        // Trả về DTO Profile
        return new UserProfileResponse(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getFullName(),
                user.getRole().getName().name()
        );
}}
