package com.Hackthon.Reccruitment_Service.Contorller;


import com.Hackthon.Reccruitment_Service.Entity.Recruitment;
import com.Hackthon.Reccruitment_Service.Service.RecruitmentService;
import com.Hackthon.Reccruitment_Service.dto.RecruitmentRequestDTO;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recruitments")
public class RecruitmentController {

    private final RecruitmentService service;

    public RecruitmentController(RecruitmentService service) {
        this.service = service;
    }

    // Student apply
    @PostMapping("/apply")
    public Recruitment apply(@RequestBody RecruitmentRequestDTO dto) {
        return service.apply(dto);
    }

    // Admin update round/status
    @PutMapping("/{id}")
    public Recruitment update(@PathVariable Long id,
                              @RequestBody RecruitmentRequestDTO dto) {
        return service.updateStatus(id, dto);
    }

    // Student applications
    @GetMapping("/student/{studentId}")
    public List<Recruitment> getByStudent(@PathVariable Long studentId) {
        return service.getByStudent(studentId);
    }

    // Company applicants
    @GetMapping("/company/{companyId}")
    public List<Recruitment> getByCompany(@PathVariable Long companyId) {
        return service.getByCompany(companyId);
    }
}
