package com.example.sd20204sof3062.controller;

import com.example.sd20204sof3062.entity.GiangVien;
import com.example.sd20204sof3062.repository.GiangVienRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/giangvien")
public class GiangVienController {
    @Autowired
    GiangVienRepo giangVienRepo;

    @GetMapping("/hien-thi")
    public List<GiangVien> hienThi(){
        return giangVienRepo.findAll();
    }

    @PostMapping("/them")
    public void them(@RequestBody GiangVien giangVien){
        giangVienRepo.save(giangVien);
    }

    @PutMapping("/sua")
    public void sua(@RequestBody GiangVien giangVien){
        giangVienRepo.save(giangVien);
    }

    @DeleteMapping("/xoa")
    public void xoa(@RequestParam("id") Integer id){
        giangVienRepo.deleteById(id);
    }

    @GetMapping("/phan-trang")
    public Page<GiangVien> phanTrang(@RequestParam(name = "page", defaultValue = "0", required = false) Integer page){
        int pageSize = 2;
        Pageable pageable = PageRequest.of(page, pageSize);
        return giangVienRepo.findAll(pageable);
    }
}
