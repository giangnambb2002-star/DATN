package com.example.datn.san_pham.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Entity
@Table(name = "SIZE")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Size {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_size")
    private Integer idSize;

    @Column(name = "ten_size", length = 10)
    private String tenSize;

    @Column(name = "phu_thu", precision = 18, scale = 2)
    private BigDecimal phuThu;

    @Column(name = "thu_tu")
    private Integer thuTu;
}
