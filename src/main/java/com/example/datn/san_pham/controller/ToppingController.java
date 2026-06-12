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

import com.example.datn.san_pham.model.Topping;
import com.example.datn.san_pham.service.ToppingService;

@RestController
@RequestMapping("/api/topping")
public class ToppingController {

    @Autowired
    private ToppingService toppingService;

    @GetMapping
    public List<Topping> getAll() {
        return toppingService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Topping> getById(@PathVariable Integer id) {
        Optional<Topping> topping = toppingService.getById(id);
        if (topping.isPresent()) {
            return ResponseEntity.ok(topping.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public Topping create(@RequestBody Topping topping) {
        return toppingService.save(topping);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Topping> update(@PathVariable Integer id, @RequestBody Topping toppingDetails) {
        Optional<Topping> toppingOptional = toppingService.getById(id);
        if (toppingOptional.isPresent()) {
            Topping topping = toppingOptional.get();
            topping.setTenTopping(toppingDetails.getTenTopping());
            topping.setGiaTopping(toppingDetails.getGiaTopping());
            topping.setTrangThai(toppingDetails.getTrangThai());
            
            Topping updatedTopping = toppingService.save(topping);
            return ResponseEntity.ok(updatedTopping);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        Optional<Topping> topping = toppingService.getById(id);
        if (topping.isPresent()) {
            toppingService.delete(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
