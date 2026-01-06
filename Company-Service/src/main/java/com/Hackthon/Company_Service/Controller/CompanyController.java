package com.Hackthon.Company_Service.Controller;

import com.Hackthon.Company_Service.dto.CompanyRequestDTO;
import com.Hackthon.Company_Service.entity.Company;
import com.Hackthon.Company_Service.Service.CompanyService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/company")
public class CompanyController {

    private final CompanyService service;

    public CompanyController(CompanyService service) {
        this.service = service;
    }

    // Admin
    @PostMapping
    public Company createCompany(@Valid @RequestBody CompanyRequestDTO dto) {
        return service.createCompany(dto);
    }

    // Student/Admin
    @GetMapping("/all")
    public List<Company> getAllCompanies() {
        return service.getAllCompanies();
    }

    @GetMapping("/active")
    public List<Company> getActiveCompanies() {
        return service.getActiveCompanies();
    }

    // Admin
    @PutMapping("/{id}")
    public Company updateCompany(@PathVariable Long id,
                                 @RequestBody CompanyRequestDTO dto) {
        return service.updateCompany(id, dto);
    }

    @DeleteMapping("/{id}")
    public void deactivateCompany(@PathVariable Long id) {
        service.deactivateCompany(id);
    }

}
