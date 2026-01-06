package com.Hackthon.Company_Service.Service;

import com.Hackthon.Company_Service.Repo.CompanyRepository;
import com.Hackthon.Company_Service.dto.CompanyRequestDTO;
import com.Hackthon.Company_Service.entity.Company;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompanyService {

    private final CompanyRepository repository;

    public CompanyService(CompanyRepository repository) {
        this.repository = repository;
    }

    // Admin: Add company
    public Company createCompany(CompanyRequestDTO dto) {
        Company company = new Company();
        company.setCompanyName(dto.getCompanyName());
        company.setRole(dto.getRole());
        company.setRecruitmentStatus(dto.getRecruitmentStatus());
        company.setCurrentRound(dto.getCurrentRound());
        company.setTotalRounds(dto.getTotalRounds());
        company.setIsActive(true);

        return repository.save(company);
    }

    // Student/Admin: View all companies
    public List<Company> getAllCompanies() {
        return repository.findAll();
    }

    // Student: View only active companies
    public List<Company> getActiveCompanies() {
        return repository.findByIsActiveTrue();
    }

    // Admin: Update round or status
    public Company updateCompany(Long id, CompanyRequestDTO dto) {
        Company company = repository.findById(id).orElse(null);

        if (company == null) {
            throw new RuntimeException("Company not found");
        }

        company.setRecruitmentStatus(dto.getRecruitmentStatus());
        company.setCurrentRound(dto.getCurrentRound());


        return repository.save(company);
    }

    // Admin: Soft delete
    public void deactivateCompany(Long id) {
        Company company = repository.findById(id).orElse(null);

        if (company == null) {
            throw new RuntimeException("Company not found");
        }

        company.setIsActive(false);
        repository.save(company);
    }
}
