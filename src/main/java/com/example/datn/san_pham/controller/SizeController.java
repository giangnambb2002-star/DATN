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

import com.example.datn.san_pham.model.Size;
import com.example.datn.san_pham.service.SizeService;

@RestController
@RequestMapping("/api/size")
public class SizeController {

    @Autowired
    private SizeService sizeService;

    @GetMapping
    public List<Size> getAll() {
        return sizeService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Size> getById(@PathVariable Integer id) {
        Optional<Size> size = sizeService.getById(id);
        if (size.isPresent()) {
            return ResponseEntity.ok(size.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public Size create(@RequestBody Size size) {
        return sizeService.save(size);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Size> update(@PathVariable Integer id, @RequestBody Size sizeDetails) {
        Optional<Size> sizeOptional = sizeService.getById(id);
        if (sizeOptional.isPresent()) {
            Size size = sizeOptional.get();
            size.setTenSize(sizeDetails.getTenSize());
            size.setPhuThu(sizeDetails.getPhuThu());
            size.setThuTu(sizeDetails.getThuTu());
            
            Size updatedSize = sizeService.save(size);
            return ResponseEntity.ok(updatedSize);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        Optional<Size> size = sizeService.getById(id);
        if (size.isPresent()) {
            sizeService.delete(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
