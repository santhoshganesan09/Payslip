package com.example.Payslip.repo;

import com.example.Payslip.model.Payslip;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PayslipRepo extends JpaRepository<Payslip, Long> {
}
