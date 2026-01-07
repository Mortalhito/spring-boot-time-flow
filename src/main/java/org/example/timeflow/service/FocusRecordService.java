package org.example.timeflow.service;

import org.example.timeflow.entity.FocusRecord;
import org.example.timeflow.entity.User;
import org.example.timeflow.repository.FocusRecordRepository;
import org.example.timeflow.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FocusRecordService {

    @Autowired
    private FocusRecordRepository focusRecordRepository;

    @Autowired
    private UserRepository userRepository; // 需要添加UserRepository

    public FocusRecord saveFocusRecord(FocusRecord record, String username) {
        // 根据用户名查找用户
        Optional<User> userOptional = userRepository.findByUsername(username);
        if (userOptional.isEmpty()) {
            throw new RuntimeException("User not found: " + username);
        }

        // 设置用户关联
        record.setUser(userOptional.get());
        return focusRecordRepository.save(record);
    }

    public List<FocusRecord> getFocusRecordsByUser(String username) {
        Optional<User> userOptional = userRepository.findByUsername(username);
        if (userOptional.isEmpty()) {
            throw new RuntimeException("User not found: " + username);
        }
        return focusRecordRepository.findByUser(userOptional.get());
    }

    public List<FocusRecord> getFocusRecordsByUserAndDate(String username, String date) {
        Optional<User> userOptional = userRepository.findByUsername(username);
        if (userOptional.isEmpty()) {
            throw new RuntimeException("User not found: " + username);
        }
        return focusRecordRepository.findByUserAndDate(userOptional.get(), date);
    }
}