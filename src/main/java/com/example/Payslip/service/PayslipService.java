package com.example.Payslip.service;

import com.example.Payslip.model.Payslip;
import com.example.Payslip.repo.PayslipRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PayslipService {

    @Autowired
    private PayslipRepo payslipRepo;

    public List<Payslip> getAllPayslips() {
        return payslipRepo.findAll();
    }


    public Payslip getPayslipById(Long id) {
        return payslipRepo.findById(id).orElse(null);
    }


    public Payslip savePayslip(Payslip payslip) {
        return payslipRepo.save(payslip);
    }


    public void deletePayslip(Long id) {
        payslipRepo.deleteById(id);
    }
}
