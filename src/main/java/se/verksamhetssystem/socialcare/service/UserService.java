package se.verksamhetssystem.socialcare.service;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import se.verksamhetssystem.socialcare.dto.CreateUserRequest;
import se.verksamhetssystem.socialcare.entity.User;
import se.verksamhetssystem.socialcare.exception.EmailAlreadyExistsException;
import se.verksamhetssystem.socialcare.exception.UserNotFoundException;
import se.verksamhetssystem.socialcare.repository.UserRepository;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public Page<User> findAll(Pageable pageable) {
        return userRepository.findAll(pageable);
    }

    public User findById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
    }

    public User createUser(CreateUserRequest request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new EmailAlreadyExistsException(request.email());
        }

        User user = new User();
        user.setName(request.name());
        user.setEmail(request.email());
        user.setRole(request.role());

        return userRepository.save(user);
    }

}
