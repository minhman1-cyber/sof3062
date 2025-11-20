package com.example.sd20204sof3062.entity;

import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "khoa")
public class Khoa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer ma_khoa;

    @Column(name = " ten_khoa")
    private String tenKhoa;

    @Column(name = "so_giao_vu")
    private Integer soGiaoVu;


}
