package org.example.reportservice.repository;

import org.example.reportservice.model.ProductReport;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductReportRepository extends JpaRepository<ProductReport, Integer> {

    List<ProductReport> findByOrderReportId(int orderReportId);

    void deleteByOrderReportId(int orderReportId); // ✅ thêm
}
