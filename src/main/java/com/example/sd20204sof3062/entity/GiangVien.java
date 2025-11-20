package com.example.sd20204sof3062.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "giang_vien")
public class GiangVien {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer ma_gv;

    @Column(name = "ten_gv")
    private String tenGv;

    @Column(name = "tuoi")
    private Integer tuoi;

    @Column(name = "ngay_sinh")
    private Date ngaySinh;

    @Column(name = "gioi_tinh")
    private Boolean gioiTinh;

    @ManyToOne
    @JoinColumn(name = "ma_khoa", referencedColumnName = "ma_khoa")
    private Khoa khoa;
}
