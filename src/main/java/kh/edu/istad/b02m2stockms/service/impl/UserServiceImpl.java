package kh.edu.istad.b02m2stockms.service.impl;

import kh.edu.istad.b02m2stockms.dio.UserResponse;
import kh.edu.istad.b02m2stockms.dio.UserCreateRequest;
import kh.edu.istad.b02m2stockms.dio.UserUpdateRequest;
import kh.edu.istad.b02m2stockms.mapper.UserMapper;
import kh.edu.istad.b02m2stockms.model.User;
import kh.edu.istad.b02m2stockms.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public UserResponse updateById(UUID id, UserUpdateRequest userUpdateRequest) {
        User updateUser = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        updateUser.setName(userUpdateRequest.name());
        updateUser.setIsActive(userUpdateRequest.isActive());

        User updatedUser = userRepository.save(updateUser);
        return userMapper.mapUserToUserResponse(updatedUser);
    }

    @Override
    public void delete(UUID id) {
        if (!userRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found");
        }
        userRepository.deleteById(id);
    }


    @Override
    public UserResponse create(UserCreateRequest userCreateRequest) {
        if (userRepository.existsByUsername(userCreateRequest.username())) {
            throw new ResponseStatusException(HttpStatus
                    .CONFLICT, "Username already exits");
        }
        User user = userMapper.mapUserCreateRequestToUser(userCreateRequest);
        user.setIsActive(true);

        User savedUser = userRepository.save(user);
        return userMapper.mapUserToUserResponse(savedUser);
    }


    public UserResponse chekUsername(UserCreateRequest userCreateRequest) {
        if (userRepository.checkUsername(userCreateRequest.username())) {
            throw new ResponseStatusException(HttpStatus
                    .CONFLICT, "Username already exits");
        }
        User user = userMapper.mapUserCreateRequestToUser(userCreateRequest);
        user.setIsActive(true);

        User savedUser = userRepository.save(user);
        return userMapper.mapUserToUserResponse(savedUser);
    }




    @Override
    public Page<UserResponse> getAllWithPaging(int pageNumber, int pageSize) {
        Pageable pageable= PageRequest.of(pageNumber, pageSize);
        return userRepository.findAll(pageable)
                .map(userMapper::mapUserToUserResponse);
    }

    @Override
    public List<UserResponse> getAll() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::mapUserToUserResponse)
                .toList();
    }
    @Override
    public UserResponse getById(UUID id) {
        return userRepository.findById(id)
                .map(userMapper::mapUserToUserResponse)
                .orElseThrow(()->new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User Not Found"
                ));
    }
}
