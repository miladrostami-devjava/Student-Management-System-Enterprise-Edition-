package com.docker.repository;

import com.docker.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // 1. Advanced JPQL: Find active students by major and minimum age
    @Query("SELECT s FROM Student s WHERE s.isActive = true AND s.major = :major AND s.age >= :minAge")
    List<Student> findActiveStudentsByMajorAndAge(@Param("major") String major, @Param("minAge") Integer minAge);

    // 2. Native Query: Count students grouped by major
    @Query(value = "SELECT major, COUNT(*) FROM students GROUP BY major", nativeQuery = true)
    List<Object[]> countStudentsByMajor();

    // 3. JPQL with Pattern Matching (LIKE)
    @Query("SELECT s FROM Student s WHERE s.email LIKE %:domain")
    List<Student> findStudentsByEmailDomain(@Param("domain") String domain);

    // 4. Modifying Query: Update status for a list of IDs
    @Modifying
    @Transactional
    @Query("UPDATE Student s SET s.isActive = :status WHERE s.id IN :ids")
    void updateStudentStatusBatch(@Param("ids") List<Long> ids, @Param("status") Boolean status);

    // Standard JPA method check
    boolean existsByEmail(String email);
}