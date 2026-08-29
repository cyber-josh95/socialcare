package se.verksamhetssystem.socialcare.dto;
import se.verksamhetssystem.socialcare.entity.Role;
import java.time.LocalDateTime;

public record UserDTO(
    Long id,
    String name,
    String email,
    Role role,
    LocalDateTime createdAt
) {
}
