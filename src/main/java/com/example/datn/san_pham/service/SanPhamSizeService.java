package com.example.datn.san_pham.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.datn.san_pham.model.SanPhamSize;
import com.example.datn.san_pham.repository.SanPhamSizeRepository;

@Service
public class SanPhamSizeService {

    @Autowired
    private SanPhamSizeRepository sanPhamSizeRepository;

    public List<SanPhamSize> getAll() {
        return sanPhamSizeRepository.findAll();
    }

    public Optional<SanPhamSize> getById(Integer id) {
        return sanPhamSizeRepository.findById(id);
    }

    public List<SanPhamSize> getBySanPhamId(Integer idSanPham) {
        return sanPhamSizeRepository.findByIdSanPham(idSanPham);
    }

    public SanPhamSize save(SanPhamSize sanPhamSize) {
        return sanPhamSizeRepository.save(sanPhamSize);
    }

    @Transactional
    public void delete(Integer id) {
        sanPhamSizeRepository.deleteById(id);
    }

    @Transactional
    public void deleteBySanPhamId(Integer idSanPham) {
        sanPhamSizeRepository.deleteByIdSanPham(idSanPham);
    }
}
