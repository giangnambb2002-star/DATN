package com.example.datn.san_pham.repository;

import com.example.datn.san_pham.model.SanPhamSize;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SanPhamSizeRepository extends JpaRepository<SanPhamSize, Integer> {
    List<SanPhamSize> findByIdSanPham(Integer idSanPham);
    void deleteByIdSanPham(Integer idSanPham);
}
