package se.verksamhetssystem.socialcare.controller;

import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
// import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import se.verksamhetssystem.socialcare.dto.UserDTO;
import se.verksamhetssystem.socialcare.mapper.UserMapper;
import se.verksamhetssystem.socialcare.entity.User;
import se.verksamhetssystem.socialcare.service.UserService;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final UserMapper userMapper;

    @GetMapping
    // @PreAuthorize("isAuthenticated()")
    public ResponseEntity<Page<UserDTO>> getAllUsers(@ParameterObject Pageable pageable) {
        Page<User> users = userService.findAll(pageable);
        Page<UserDTO> userDTOs = users.map(userMapper::toDTO);
        return ResponseEntity.ok(userDTOs);
    }

    @GetMapping("/{id}")
    // @PreAuthorize("isAuthenticated()")
    public ResponseEntity<UserDTO> getUserById(@PathVariable Long id) {
        User user = userService.findById(id);
        UserDTO userDTO = userMapper.toDTO(user);
        return ResponseEntity.ok(userDTO);
    }

}
