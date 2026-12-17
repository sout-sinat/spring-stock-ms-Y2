package kh.edu.istad.b02m2stockms.mapper;

import kh.edu.istad.b02m2stockms.dio.UserResponse;
import kh.edu.istad.b02m2stockms.dio.UserCreateRequest;
import kh.edu.istad.b02m2stockms.model.User;
import org.mapstruct.Mapper;

    @Mapper(componentModel = "spring")
    public interface UserMapper {
        //    what is source?
        //  what is target?
        UserResponse mapUserToUserResponse(User user);

        User mapUserCreateRequestToUser(UserCreateRequest userCreateRequest);

    }
