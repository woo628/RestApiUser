package com.example.restapiuser.service;

import com.example.restapiuser.dto.UserResponse;
import com.example.restapiuser.entity.UserEntity;
import com.example.restapiuser.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // userentity(table) > userersponse (화면 출력(비번뺴고))
    public List<UserResponse> findUsers(String keyword) {
        List<UserEntity> users;
        if (keyword == null || keyword.isEmpty()) {
            users = userRepository.findAllByOrderByIndateAsc();
        } else {
            users = userRepository.findByUseridContainingIgnoreCaseOrderByIndateAsc(keyword.trim());
        }
        return users.stream()
                .map(UserResponse::from) // 모든 요소에 함수 적용해서 새로운 stream 생성
                .toList(); // list.stream() -> arraylist로 변경
    }
}
