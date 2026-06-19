package com.example.datn.san_pham.repository;

import com.example.datn.san_pham.model.SanPham;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SanPhamRepository extends JpaRepository<SanPham, Integer> {
    List<SanPham> findByIdDanhMuc(Integer idDanhMuc);
    List<SanPham> findByTenSanPhamContainingIgnoreCase(String tenSanPham);
    List<SanPham> findByTenSanPhamContainingIgnoreCaseAndIdDanhMuc(String tenSanPham, Integer idDanhMuc);
}
