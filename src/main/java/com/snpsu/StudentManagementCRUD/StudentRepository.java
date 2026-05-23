package com.snpsu.StudentManagementCRUD;

import org.springframework.data.jpa.repository.JpaRepository;
// Jpa helps to connect to the Database & perform operations
// It helps with lots of built-in methods that are used for CRUD operations
public interface StudentRepository extends JpaRepository<Student, Long> {
}
