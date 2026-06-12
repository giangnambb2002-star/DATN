package com.example.datn.san_pham.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.datn.san_pham.model.Topping;
import com.example.datn.san_pham.repository.ToppingRepository;

@Service
public class ToppingService {

    @Autowired
    private ToppingRepository toppingRepository;

    public List<Topping> getAll() {
        return toppingRepository.findAll();
    }

    public Optional<Topping> getById(Integer id) {
        return toppingRepository.findById(id);
    }

    public Topping save(Topping topping) {
        return toppingRepository.save(topping);
    }

    public void delete(Integer id) {
        toppingRepository.deleteById(id);
    }
}
