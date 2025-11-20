package com.example.sd20204sof3062.repository;

import com.example.sd20204sof3062.entity.SinhVien;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SinhVienRepo extends JpaRepository<SinhVien, Integer> {
}
