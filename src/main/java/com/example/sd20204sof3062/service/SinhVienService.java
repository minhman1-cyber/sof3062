package com.example.sd20204sof3062.service;

import com.example.sd20204sof3062.entity.SinhVien;
import com.example.sd20204sof3062.exception.ApiException;
import com.example.sd20204sof3062.repository.SinhVienRepo;
import com.example.sd20204sof3062.request.SinhVienRequest;
import com.example.sd20204sof3062.response.SinhVienResponse;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SinhVienService {
    @Autowired
    SinhVienRepo sinhVienRepo;

    public List<SinhVienResponse> getALl(){
        return sinhVienRepo.findAll()
                .stream()
                .map(SinhVienResponse::new)
                .toList();
    }

    public SinhVienResponse getDetail(Integer id){
        SinhVien sinhVien = sinhVienRepo.findById(id).get();
        return new SinhVienResponse(sinhVien);

    }

    public void addSinhVien(SinhVienRequest sinhVienRequest){
        sinhVienRequest.getGioiTinh().toString();
        SinhVien sinhVien = new SinhVien();
        BeanUtils.copyProperties(sinhVienRequest, sinhVien);
        sinhVienRepo.save(sinhVien);
    }

    public void uodateSinhVien(SinhVienRequest sinhVienRequest){
        SinhVien sinhVien = new SinhVien();
        BeanUtils.copyProperties(sinhVienRequest, sinhVien);
        sinhVienRepo.save(sinhVien);
    }

    public void xoaSinhVien(Integer id){
        sinhVienRepo.findById(id).orElseThrow(() ->
            new ApiException("ID khong ton tai", "ID_NOT_FOUND")
        );
        sinhVienRepo.deleteById(id);
    }
}
