package com.example.datn.san_pham.repository;

import com.example.datn.san_pham.model.SanPhamTopping;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SanPhamToppingRepository extends JpaRepository<SanPhamTopping, Integer> {
    List<SanPhamTopping> findByIdSanPham(Integer idSanPham);
    void deleteByIdSanPham(Integer idSanPham);
}
