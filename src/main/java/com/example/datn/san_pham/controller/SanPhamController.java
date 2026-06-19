package com.example.datn.san_pham.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.datn.san_pham.model.SanPham;
import com.example.datn.san_pham.dto.SanPhamDetailDTO;
import com.example.datn.san_pham.service.SanPhamService;

@RestController
@RequestMapping("/api/san-pham")
public class SanPhamController {

    @Autowired
    private SanPhamService sanPhamService;
    
    @GetMapping
    public List<SanPham> getAll() {
        return sanPhamService.getAll();
    }

    @GetMapping("/search")
    public List<SanPham> searchAndFilter(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Integer idDanhMuc) {
        return sanPhamService.searchAndFilter(keyword, idDanhMuc);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SanPhamDetailDTO> getById(@PathVariable Integer id) {
        Optional<SanPhamDetailDTO> sanPhamDetail = sanPhamService.getDetailById(id);
        if (sanPhamDetail.isPresent()) {
            return ResponseEntity.ok(sanPhamDetail.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public SanPham create(@RequestBody SanPham sanPham) {
        return sanPhamService.save(sanPham);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SanPham> update(@PathVariable Integer id, @RequestBody SanPham sanPhamDetails) {
        Optional<SanPham> sanPhamOptional = sanPhamService.getById(id);
        if (sanPhamOptional.isPresent()) {
            SanPham sanPham = sanPhamOptional.get();
            sanPham.setTenSanPham(sanPhamDetails.getTenSanPham());
            sanPham.setGia(sanPhamDetails.getGia());
            sanPham.setMoTa(sanPhamDetails.getMoTa());
            sanPham.setHinhAnh(sanPhamDetails.getHinhAnh());
            sanPham.setTrangThai(sanPhamDetails.getTrangThai());
            sanPham.setNgayTao(sanPhamDetails.getNgayTao());
            sanPham.setIdDanhMuc(sanPhamDetails.getIdDanhMuc());
            
            SanPham updatedSanPham = sanPhamService.save(sanPham);
            return ResponseEntity.ok(updatedSanPham);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        Optional<SanPham> sanPham = sanPhamService.getById(id);
        if (sanPham.isPresent()) {
            sanPhamService.delete(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
