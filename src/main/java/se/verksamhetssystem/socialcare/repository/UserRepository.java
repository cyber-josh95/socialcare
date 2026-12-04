package se.verksamhetssystem.socialcare.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se.verksamhetssystem.socialcare.entity.User;


public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByEmail(String email);
}