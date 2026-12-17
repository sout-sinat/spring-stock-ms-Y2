package kh.edu.istad.b02m2stockms.dio;

public record UserUpdateRequest(
        String name,
        Boolean isActive
) {
}
