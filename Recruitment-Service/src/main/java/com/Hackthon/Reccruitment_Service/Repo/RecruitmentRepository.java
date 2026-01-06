package com.Hackthon.Reccruitment_Service.Repo;

import com.Hackthon.Reccruitment_Service.Entity.Recruitment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RecruitmentRepository extends JpaRepository<Recruitment, Long> {

    List<Recruitment> findByStudentId(Long studentId);

    List<Recruitment> findByCompanyId(Long companyId);
}
