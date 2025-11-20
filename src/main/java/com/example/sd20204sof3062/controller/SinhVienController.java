package com.example.sd20204sof3062.controller;

import com.example.sd20204sof3062.entity.LopHoc;
import com.example.sd20204sof3062.entity.SinhVien;
import com.example.sd20204sof3062.repository.LopHocRepo;
import com.example.sd20204sof3062.repository.SinhVienRepo;
import com.example.sd20204sof3062.request.SinhVienRequest;
import com.example.sd20204sof3062.response.SinhVienResponse;
import com.example.sd20204sof3062.service.SinhVienService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5173/")
@RequestMapping("/sinhvien")
public class SinhVienController {
    @Autowired
    SinhVienService sinhVienService;

    @Autowired
    LopHocRepo lopHocRepo;

    @GetMapping("/hien-thi")
    public List<SinhVienResponse> hienThi(){
        return sinhVienService.getALl();
    }

    @GetMapping("/lop-hoc")
    public List<LopHoc> lopHoc(){
        return lopHocRepo.findAll();
    }

    @PostMapping("/them")
    public void them(@RequestBody @Valid SinhVienRequest sinhVienRequest){
        sinhVienService.addSinhVien(sinhVienRequest);
    }

    @GetMapping("/{id}")
    public SinhVienResponse detail(@PathVariable("id") Integer id){
        return sinhVienService.getDetail(id);
    }

    @PutMapping("/sua")
    public void sua(@RequestBody @Valid SinhVienRequest sinhVienRequest){ sinhVienService.addSinhVien(sinhVienRequest); }

    @DeleteMapping("/del")
    public void xoa(@RequestParam("id") Integer id){
        sinhVienService.xoaSinhVien(id);
    }
}
