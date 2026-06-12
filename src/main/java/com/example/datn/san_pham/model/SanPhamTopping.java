package com.example.datn.san_pham.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "SAN_PHAM_TOPPING")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SanPhamTopping {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "id_san_pham")
    private Integer idSanPham;

    @Column(name = "id_topping")
    private Integer idTopping;
}
