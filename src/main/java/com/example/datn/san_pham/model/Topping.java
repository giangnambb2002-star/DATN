package com.example.datn.san_pham.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Entity
@Table(name = "TOPPING")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Topping {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_topping")
    private Integer idTopping;

    @Column(name = "ten_topping", length = 100)
    private String tenTopping;

    @Column(name = "gia_topping", precision = 18, scale = 2)
    private BigDecimal giaTopping;

    @Column(name = "trang_thai")
    private Integer trangThai;
}
