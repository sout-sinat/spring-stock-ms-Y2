package kh.edu.istad.b02m2stockms.service.impl;

import kh.edu.istad.b02m2stockms.dio.UserResponse;
import kh.edu.istad.b02m2stockms.dio.UserCreateRequest;
import kh.edu.istad.b02m2stockms.dio.UserUpdateRequest;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.UUID;

public interface UserService {
//    get all user with
    Page<UserResponse>getAllWithPaging(int pageNumber, int pageSize);
//    your Logic
    List<UserResponse> getAll();
    UserResponse getById(UUID id);
    UserResponse create(UserCreateRequest userCreateRequest);
    UserResponse updateById(UUID id, UserUpdateRequest userUpdateRequest);
    void delete(UUID id);

}
