package com.hostel.repository;

import com.hostel.model.GatePass;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface GatePassRepository extends MongoRepository<GatePass, String> {
    List<GatePass> findByStudentId(String studentId);
    List<GatePass> findByStatus(String status);
}
