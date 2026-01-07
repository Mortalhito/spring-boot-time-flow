package org.example.timeflow.repository;

import org.example.timeflow.entity.FocusRecord;
import org.example.timeflow.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FocusRecordRepository extends JpaRepository<FocusRecord,Long> {
    List<FocusRecord> findByUser(User user);
    List<FocusRecord> findByUserAndDate(User user, String date);
}
