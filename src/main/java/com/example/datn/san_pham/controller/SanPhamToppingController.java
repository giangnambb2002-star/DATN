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

import com.example.datn.san_pham.model.SanPhamTopping;
import com.example.datn.san_pham.service.SanPhamToppingService;

@RestController
@RequestMapping("/api/san-pham-topping")
public class SanPhamToppingController {

    @Autowired
    private SanPhamToppingService sanPhamToppingService;

    @GetMapping
    public List<SanPhamTopping> getAll() {
        return sanPhamToppingService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<SanPhamTopping> getById(@PathVariable Integer id) {
        Optional<SanPhamTopping> optional = sanPhamToppingService.getById(id);
        return optional.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public SanPhamTopping create(@RequestBody SanPhamTopping sanPhamTopping) {
        return sanPhamToppingService.save(sanPhamTopping);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SanPhamTopping> update(@PathVariable Integer id, @RequestBody SanPhamTopping details) {
        Optional<SanPhamTopping> optional = sanPhamToppingService.getById(id);
        if (optional.isPresent()) {
            SanPhamTopping sanPhamTopping = optional.get();
            sanPhamTopping.setIdSanPham(details.getIdSanPham());
            sanPhamTopping.setIdTopping(details.getIdTopping());
            SanPhamTopping updated = sanPhamToppingService.save(sanPhamTopping);
            return ResponseEntity.ok(updated);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        Optional<SanPhamTopping> optional = sanPhamToppingService.getById(id);
        if (optional.isPresent()) {
            sanPhamToppingService.delete(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
