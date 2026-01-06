package com.Hackthon.Reccruitment_Service.Service;


import com.Hackthon.Reccruitment_Service.Entity.Recruitment;
import com.Hackthon.Reccruitment_Service.Repo.RecruitmentRepository;
import com.Hackthon.Reccruitment_Service.dto.RecruitmentRequestDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecruitmentService {

    private final RecruitmentRepository repository;

    public RecruitmentService(RecruitmentRepository repository) {
        this.repository = repository;
    }

    // Student applies to company
    public Recruitment apply(RecruitmentRequestDTO dto) {
        Recruitment recruitment = new Recruitment();
        recruitment.setStudentId(dto.getStudentId());
        recruitment.setCompanyId(dto.getCompanyId());

        return repository.save(recruitment);
    }

    // Admin updates round or status
    public Recruitment updateStatus(Long id, RecruitmentRequestDTO dto) {
        Recruitment recruitment = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Recruitment record not found"));

        if (dto.getCurrentRound() != null) {
            recruitment.setCurrentRound(dto.getCurrentRound());
        }

        if (dto.getStatus() != null) {
            recruitment.setStatus(dto.getStatus());
        }

        return repository.save(recruitment);
    }

    // Get all applications of a student
    public List<Recruitment> getByStudent(Long studentId) {
        return repository.findByStudentId(studentId);
    }

    // Get all applicants of a company
    public List<Recruitment> getByCompany(Long companyId) {
        return repository.findByCompanyId(companyId);
    }
}
