package com.hostel.repository;

import com.hostel.model.MessMenu;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface MessMenuRepository extends MongoRepository<MessMenu, String> {
}
