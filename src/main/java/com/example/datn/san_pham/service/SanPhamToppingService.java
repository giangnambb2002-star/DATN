package com.example.datn.san_pham.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.datn.san_pham.model.SanPhamTopping;
import com.example.datn.san_pham.repository.SanPhamToppingRepository;

@Service
public class SanPhamToppingService {

    @Autowired
    private SanPhamToppingRepository sanPhamToppingRepository;

    public List<SanPhamTopping> getAll() {
        return sanPhamToppingRepository.findAll();
    }

    public Optional<SanPhamTopping> getById(Integer id) {
        return sanPhamToppingRepository.findById(id);
    }

    public List<SanPhamTopping> getBySanPhamId(Integer idSanPham) {
        return sanPhamToppingRepository.findByIdSanPham(idSanPham);
    }

    public SanPhamTopping save(SanPhamTopping sanPhamTopping) {
        return sanPhamToppingRepository.save(sanPhamTopping);
    }

    @Transactional
    public void delete(Integer id) {
        sanPhamToppingRepository.deleteById(id);
    }

    @Transactional
    public void deleteBySanPhamId(Integer idSanPham) {
        sanPhamToppingRepository.deleteByIdSanPham(idSanPham);
    }
}
