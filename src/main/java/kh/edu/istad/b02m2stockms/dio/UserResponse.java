package kh.edu.istad.b02m2stockms.dio;

import java.util.UUID;

public record UserResponse(
        UUID id,
        String username,
        Boolean isActive
) {
}
