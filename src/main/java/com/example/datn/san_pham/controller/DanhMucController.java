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

import com.example.datn.san_pham.model.DanhMuc;
import com.example.datn.san_pham.service.DanhMucService;

@RestController
@RequestMapping("/api/danh-muc")
public class DanhMucController {

    @Autowired
    private DanhMucService danhMucService;

    @GetMapping
    public List<DanhMuc> getAll() {
        return danhMucService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<DanhMuc> getById(@PathVariable Integer id) {
        Optional<DanhMuc> danhMuc = danhMucService.getById(id);
        if (danhMuc.isPresent()) {
            return ResponseEntity.ok(danhMuc.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public DanhMuc create(@RequestBody DanhMuc danhMuc) {
        return danhMucService.save(danhMuc);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DanhMuc> update(@PathVariable Integer id, @RequestBody DanhMuc danhMucDetails) {
        Optional<DanhMuc> danhMucOptional = danhMucService.getById(id);
        if (danhMucOptional.isPresent()) {
            DanhMuc danhMuc = danhMucOptional.get();
            danhMuc.setTenDanhMuc(danhMucDetails.getTenDanhMuc());
            danhMuc.setMoTa(danhMucDetails.getMoTa());
            danhMuc.setTrangThai(danhMucDetails.getTrangThai());
            
            DanhMuc updatedDanhMuc = danhMucService.save(danhMuc);
            return ResponseEntity.ok(updatedDanhMuc);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        Optional<DanhMuc> danhMuc = danhMucService.getById(id);
        if (danhMuc.isPresent()) {
            danhMucService.delete(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
