package com.example.datn.san_pham.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.datn.san_pham.model.SanPham;
import com.example.datn.san_pham.model.DanhMuc;
import com.example.datn.san_pham.model.Size;
import com.example.datn.san_pham.model.Topping;
import com.example.datn.san_pham.dto.SanPhamDetailDTO;
import com.example.datn.san_pham.repository.SanPhamRepository;
import com.example.datn.san_pham.repository.DanhMucRepository;
import com.example.datn.san_pham.repository.SanPhamSizeRepository;
import com.example.datn.san_pham.repository.SizeRepository;
import com.example.datn.san_pham.repository.SanPhamToppingRepository;
import com.example.datn.san_pham.repository.ToppingRepository;

@Service
public class SanPhamService {

    @Autowired
    private SanPhamRepository sanPhamRepository;

    @Autowired
    private DanhMucRepository danhMucRepository;

    @Autowired
    private SanPhamSizeRepository sanPhamSizeRepository;

    @Autowired
    private SizeRepository sizeRepository;

    @Autowired
    private SanPhamToppingRepository sanPhamToppingRepository;

    @Autowired
    private ToppingRepository toppingRepository;

    public List<SanPham> getAll() {
        return sanPhamRepository.findAll();
    }

    public Optional<SanPham> getById(Integer id) {
        return sanPhamRepository.findById(id);
    }

    public SanPham save(SanPham sanPham) {
        return sanPhamRepository.save(sanPham);
    }

    public void delete(Integer id) {
        sanPhamRepository.deleteById(id);
    }

    public List<SanPham> searchAndFilter(String keyword, Integer idDanhMuc) {
        if (keyword != null && !keyword.trim().isEmpty()) {
            if (idDanhMuc != null) {
                return sanPhamRepository.findByTenSanPhamContainingIgnoreCaseAndIdDanhMuc(keyword, idDanhMuc);
            } else {
                return sanPhamRepository.findByTenSanPhamContainingIgnoreCase(keyword);
            }
        } else if (idDanhMuc != null) {
            return sanPhamRepository.findByIdDanhMuc(idDanhMuc);
        } else {
            return sanPhamRepository.findAll();
        }
    }

    public Optional<SanPhamDetailDTO> getDetailById(Integer id) {
        return sanPhamRepository.findById(id).map(sanPham -> {
            DanhMuc danhMuc = null;
            if (sanPham.getIdDanhMuc() != null) {
                danhMuc = danhMucRepository.findById(sanPham.getIdDanhMuc()).orElse(null);
            }

            // Get sizes
            List<Integer> sizeIds = sanPhamSizeRepository.findByIdSanPham(sanPham.getIdSanPham())
                    .stream()
                    .map(com.example.datn.san_pham.model.SanPhamSize::getIdSize)
                    .toList();
            List<Size> listSize = sizeRepository.findAllById(sizeIds);

            // Get toppings
            List<Integer> toppingIds = sanPhamToppingRepository.findByIdSanPham(sanPham.getIdSanPham())
                    .stream()
                    .map(com.example.datn.san_pham.model.SanPhamTopping::getIdTopping)
                    .toList();
            List<Topping> listTopping = toppingRepository.findAllById(toppingIds);

            return new SanPhamDetailDTO(sanPham, danhMuc, listSize, listTopping);
        });
    }
}
