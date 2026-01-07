package org.example.timeflow.controller;

import org.example.timeflow.dto.FocusRecordDTO;
import org.example.timeflow.entity.FocusRecord;
import org.example.timeflow.service.FocusRecordService;
import org.example.timeflow.utils.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/focus")
public class FocusRecordController {

    @Autowired
    private FocusRecordService focusRecordService;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping
    public ResponseEntity<FocusRecord> createFocusRecord(
            @RequestBody FocusRecordDTO recordDTO,
            @RequestHeader("Authorization") String token) {

        String username = jwtUtil.getUsernameFromToken(token.substring(7));

        FocusRecord record = new FocusRecord();
        record.setDate(recordDTO.getDate());
        record.setTime(recordDTO.getTime());
        record.setFocusMinutes(recordDTO.getFocusMinutes());

        FocusRecord savedRecord = focusRecordService.saveFocusRecord(record, username);
        return ResponseEntity.ok(savedRecord);
    }

    @GetMapping
    public ResponseEntity<List<FocusRecord>> getFocusRecords(
            @RequestParam(required = false) String date,
            @RequestHeader("Authorization") String token) {

        String username = jwtUtil.getUsernameFromToken(token.substring(7));
        List<FocusRecord> records;

        if (date != null) {
            records = focusRecordService.getFocusRecordsByUserAndDate(username, date);
        } else {
            records = focusRecordService.getFocusRecordsByUser(username);
        }

        return ResponseEntity.ok(records);
    }
}