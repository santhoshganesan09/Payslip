package com.example.Payslip.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "payslip")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Payslip {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Employee info
    private String name;
    private String employeeId; // 'id' from form -> rename to avoid PK clash
    private String designation;
    private String department;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dateOfJoining;

    private String bankName;
    private String bankAC;
    private String pan;

    // Earnings (use BigDecimal)
    @Column(precision = 15, scale = 2)
    private BigDecimal basic = BigDecimal.ZERO;
    @Column(precision = 15, scale = 2)
    private BigDecimal hra = BigDecimal.ZERO;
    @Column(precision = 15, scale = 2)
    private BigDecimal conveyance = BigDecimal.ZERO;
    @Column(precision = 15, scale = 2)
    private BigDecimal transport = BigDecimal.ZERO;
    @Column(precision = 15, scale = 2)
    private BigDecimal medical = BigDecimal.ZERO;
    @Column(precision = 15, scale = 2)
    private BigDecimal salaryGross = BigDecimal.ZERO;
    @Column(precision = 15, scale = 2)
    private BigDecimal pfEmployer = BigDecimal.ZERO;
    @Column(precision = 15, scale = 2)
    private BigDecimal esiEmployer = BigDecimal.ZERO;
    @Column(precision = 15, scale = 2)
    private BigDecimal medicalOther = BigDecimal.ZERO;
    @Column(precision = 15, scale = 2)
    private BigDecimal telephone = BigDecimal.ZERO;
    @Column(precision = 15, scale = 2)
    private BigDecimal others = BigDecimal.ZERO;

    // Deductions
    @Column(precision = 15, scale = 2)
    private BigDecimal pfEmployee = BigDecimal.ZERO;
    @Column(precision = 15, scale = 2)
    private BigDecimal esiEmployee = BigDecimal.ZERO;
    @Column(precision = 15, scale = 2)
    private BigDecimal loan = BigDecimal.ZERO;
    @Column(precision = 15, scale = 2)
    private BigDecimal tax = BigDecimal.ZERO;


}
