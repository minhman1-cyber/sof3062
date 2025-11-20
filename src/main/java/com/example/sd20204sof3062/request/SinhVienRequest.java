package com.example.sd20204sof3062.request;

import com.example.sd20204sof3062.entity.LopHoc;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.sql.Date;


import java.sql.Date;
@Data
public class SinhVienRequest {
    private Integer id;

    @NotBlank(message = "ten ko duocj")
    private String ten;

    @NotNull(message = "Tuoi ko duocj")
    private Integer tuoi;

    private Date ngaySinh;


    private Boolean gioiTinh;

    private LopHoc lopHoc;
}
