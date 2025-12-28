package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import com.examly.springapp.model.LoanType;
import com.examly.springapp.service.LoanTypeService;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/loantypes")
public class LoanTypeController {
    
    @Autowired
    private LoanTypeService loanTypeService;
    
    @PostMapping
    public ResponseEntity<LoanType> createLoanType(@RequestBody LoanType loanType) {
        LoanType savedLoanType = loanTypeService.saveLoanType(loanType);
        return new ResponseEntity<>(savedLoanType, HttpStatus.CREATED);
    }
    
    @GetMapping
    public ResponseEntity<List<LoanType>> getAllLoanTypes() {
        List<LoanType> loanTypes = loanTypeService.getAllLoanTypes();
        return ResponseEntity.ok(loanTypes);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<LoanType> getLoanTypeById(@PathVariable Long id) {
        Optional<LoanType> loanType = loanTypeService.getLoanTypeById(id);
        return loanType.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<LoanType> updateLoanType(@PathVariable Long id, @RequestBody LoanType loanType) {
        LoanType updatedLoanType = loanTypeService.updateLoanType(id, loanType);
        return ResponseEntity.ok(updatedLoanType);
    }
}