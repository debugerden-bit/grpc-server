package com.example.server.user.service;

import com.example.server.user.*;
import com.example.server.user.model.User;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;

@GrpcService
public class UserService extends UserServiceGrpc.UserServiceImplBase {

    @Override
    public void get(UserGetRequest userGetRequest, StreamObserver<UserResponse> responseObserver) {

        System.out.println("Get called: " + userGetRequest.toString());

        User user = getUser();
        UserResponse response = buildUserResponse(user);

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void save(UserCreateRequest userCreateRequest, StreamObserver<UserResponse> responseObserver) {
        User user = getUser(userCreateRequest);
        UserResponse userResponse = buildUserResponse(user);

        responseObserver.onNext(userResponse);
        responseObserver.onCompleted();
    }

    @Override
    public void update(UserUpdateRequest userUpdateRequest, StreamObserver<UserResponse> responseObserver) {
        User user = getUser(userUpdateRequest);
        UserResponse userResponse = buildUserResponse(user);

        responseObserver.onNext(userResponse);
        responseObserver.onCompleted();
    }

    private User getUser() {
        return User.builder()
                .id("id")
                .name("name")
                .email("email")
                .createdAt(System.currentTimeMillis())
                .build();
    }

    private User getUser(UserCreateRequest request) {
        return User.builder()
                .id("id")
                .email(request.getEmail())
                .name(request.getName())
                .createdAt(System.currentTimeMillis())
                .build();
    }

    private User getUser(UserUpdateRequest request) {
        return User.builder()
                .id("id")
                .email(request.getEmail())
                .name(request.getName())
                .createdAt(System.currentTimeMillis())
                .build();
    }

    private UserResponse buildUserResponse(User user) {
        return UserResponse.newBuilder()
                .setId(user.getId())
                .setEmail(user.getEmail())
                .setName(user.getName())
                .setCreatedAt(user.getCreatedAt())
                .build();
    }
}