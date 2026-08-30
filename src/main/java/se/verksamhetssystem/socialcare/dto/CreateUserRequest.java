package se.verksamhetssystem.socialcare.dto;

import se.verksamhetssystem.socialcare.entity.Role;

public record CreateUserRequest(
        String name,
        String email,
        Role role) {
}