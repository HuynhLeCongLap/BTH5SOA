package org.example.reportservice.repository;

import org.example.reportservice.model.OrderReport;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderReportRepository extends JpaRepository<OrderReport, Integer> {}
