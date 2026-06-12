package com.example.datn.san_pham.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.datn.san_pham.model.Size;
import com.example.datn.san_pham.repository.SizeRepository;

@Service
public class SizeService {

    @Autowired
    private SizeRepository sizeRepository;

    public List<Size> getAll() {
        return sizeRepository.findAll();
    }

    public Optional<Size> getById(Integer id) {
        return sizeRepository.findById(id);
    }

    public Size save(Size size) {
        return sizeRepository.save(size);
    }

    public void delete(Integer id) {
        sizeRepository.deleteById(id);
    }
}
