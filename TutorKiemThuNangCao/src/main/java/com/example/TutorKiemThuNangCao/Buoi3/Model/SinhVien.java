package com.example.TutorKiemThuNangCao.Buoi3.Model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SinhVien {
    private String id;
    private String ten;
    private Double diem;
    private String lop;
    private Integer tuoi;
}
