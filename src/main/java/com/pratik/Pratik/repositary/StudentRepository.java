package com.pratik.Pratik.repositary;

import com.pratik.Pratik.model.Student;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface StudentRepository extends MongoRepository<Student, String> {

}
