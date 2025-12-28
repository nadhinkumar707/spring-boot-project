package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.LoanType;
import com.examly.springapp.repository.LoanTypeRepo;
import java.util.List;
import java.util.Optional;

@Service
public class LoanTypeService {
    
    @Autowired
    private LoanTypeRepo loanTypeRepo;
    
    public LoanType saveLoanType(LoanType loanType) {
        return loanTypeRepo.save(loanType);
    }
    
    public List<LoanType> getAllLoanTypes() {
        return loanTypeRepo.findAll();
    }
    
    public Optional<LoanType> getLoanTypeById(Long id) {
        return loanTypeRepo.findById(id);
    }
    
    public LoanType updateLoanType(Long id, LoanType loanType) {
        loanType.setLoanTypeId(id);
        return loanTypeRepo.save(loanType);
    }
}
