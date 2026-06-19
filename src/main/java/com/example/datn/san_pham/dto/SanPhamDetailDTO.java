package com.example.datn.san_pham.dto;

import com.example.datn.san_pham.model.DanhMuc;
import com.example.datn.san_pham.model.SanPham;
import com.example.datn.san_pham.model.Size;
import com.example.datn.san_pham.model.Topping;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SanPhamDetailDTO {
    private SanPham sanPham;
    private DanhMuc danhMuc;
    private List<Size> listSize;
    private List<Topping> listTopping;
}
