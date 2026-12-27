
package com.smarttax.smarttax.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "income_details")
public class Income {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false, length = 10)
    private String financialYear;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal salaryIncome = BigDecimal.ZERO;

    @Column(precision = 15, scale = 2)
    private BigDecimal housePropertyIncome = BigDecimal.ZERO;

    @Column(precision = 15, scale = 2)
    private BigDecimal businessIncome = BigDecimal.ZERO;

    @Column(precision = 15, scale = 2)
    private BigDecimal capitalGains = BigDecimal.ZERO;

    @Column(precision = 15, scale = 2)
    private BigDecimal otherIncome = BigDecimal.ZERO;

    private LocalDateTime createdAt;

    @PrePersist
    public void onCreate() {
        createdAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getFinancialYear() {
        return financialYear;
    }

    public void setFinancialYear(String financialYear) {
        this.financialYear = financialYear;
    }

    public BigDecimal getSalaryIncome() {
        return salaryIncome;
    }

    public void setSalaryIncome(BigDecimal salaryIncome) {
        this.salaryIncome = salaryIncome;
    }

    public BigDecimal getHousePropertyIncome() {
        return housePropertyIncome;
    }

    public void setHousePropertyIncome(BigDecimal housePropertyIncome) {
        this.housePropertyIncome = housePropertyIncome;
    }

    public BigDecimal getBusinessIncome() {
        return businessIncome;
    }

    public void setBusinessIncome(BigDecimal businessIncome) {
        this.businessIncome = businessIncome;
    }

    public BigDecimal getCapitalGains() {
        return capitalGains;
    }

    public void setCapitalGains(BigDecimal capitalGains) {
        this.capitalGains = capitalGains;
    }

    public BigDecimal getOtherIncome() {
        return otherIncome;
    }

    public void setOtherIncome(BigDecimal otherIncome) {
        this.otherIncome = otherIncome;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
