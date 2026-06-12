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
import org.springframework.web.bind.annotation.RestController;

import com.example.datn.san_pham.model.SanPhamSize;
import com.example.datn.san_pham.service.SanPhamSizeService;

@RestController
@RequestMapping("/api/san-pham-size")
public class SanPhamSizeController {

    @Autowired
    private SanPhamSizeService sanPhamSizeService;

    @GetMapping
    public List<SanPhamSize> getAll() {
        return sanPhamSizeService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<SanPhamSize> getById(@PathVariable Integer id) {
        Optional<SanPhamSize> size = sanPhamSizeService.getById(id);
        return size.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public SanPhamSize create(@RequestBody SanPhamSize sanPhamSize) {
        return sanPhamSizeService.save(sanPhamSize);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SanPhamSize> update(@PathVariable Integer id, @RequestBody SanPhamSize details) {
        Optional<SanPhamSize> optional = sanPhamSizeService.getById(id);
        if (optional.isPresent()) {
            SanPhamSize size = optional.get();
            size.setIdSanPham(details.getIdSanPham());
            size.setIdSize(details.getIdSize());
            SanPhamSize updated = sanPhamSizeService.save(size);
            return ResponseEntity.ok(updated);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        Optional<SanPhamSize> optional = sanPhamSizeService.getById(id);
        if (optional.isPresent()) {
            sanPhamSizeService.delete(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
