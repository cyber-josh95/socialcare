package se.verksamhetssystem.socialcare.mapper;
import org.springframework.stereotype.Component;
import se.verksamhetssystem.socialcare.dto.UserDTO;
import se.verksamhetssystem.socialcare.entity.User;

@Component
public class UserMapper {
    public UserDTO toDTO(User user) {
        return new UserDTO(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getRole(),
                user.getCreatedAt()
        );
    }
}
