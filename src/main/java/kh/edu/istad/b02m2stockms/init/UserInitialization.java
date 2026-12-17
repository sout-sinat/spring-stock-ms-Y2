package kh.edu.istad.b02m2stockms.init;

import jakarta.annotation.PostConstruct;
import kh.edu.istad.b02m2stockms.model.User;
import kh.edu.istad.b02m2stockms.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@RequiredArgsConstructor
public class UserInitialization {

    private final UserRepository userRepository;
    @PostConstruct
    void init() {
        log.info("Initialization user data");
        // 1. Create entity object
        User user1 = new User();
        user1.setName("Admin");
        user1.setUsername("sinat");
        user1.setPassword("12345");
        user1.setIsActive(true);

        User user2 = new User();
        user2.setName("Editor");
        user2.setUsername("Eliya");
        user2.setPassword("12345");
        user2.setIsActive(true);

        User user3 = new User();
        user3.setName("customer");
        user3.setUsername("meng try");
        user3.setPassword("12345");
        user3.setIsActive(true);

        saveIfMissing(user1);
        saveIfMissing(user2);
        saveIfMissing(user3);

    }

    private void saveIfMissing(User user) {
        if (!userRepository.existsByUsername(user.getUsername())) {
            userRepository.save(user);
        }
    }
}
