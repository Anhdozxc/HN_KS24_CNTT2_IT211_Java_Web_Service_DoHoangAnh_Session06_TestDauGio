package com.example.hnk24cntt2_dohoanganh_kiemtrathuchanhsession07.repository;

import com.example.hnk24cntt2_dohoanganh_kiemtrathuchanhsession07.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
}
