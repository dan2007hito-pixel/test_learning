package com.example.TutorKiemThuNangCao.Buoi3.Service;

import com.example.TutorKiemThuNangCao.Buoi3.Model.SinhVien;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SinhVienService {
    List<SinhVien> list;
    public SinhVienService(){
        list = new ArrayList<>(Arrays.asList(
                new SinhVien("SV01", "Sinh vien 01", 9d, "SD20201", 18),
                new SinhVien("SV02", "Sinh vien 02", 8d, "SD20202", 14),
                new SinhVien("SV03", "Sinh vien 03", 9.6d, "SD20203", 18)
        ));
    }

    public boolean Them(SinhVien sinhVien){
        if (sinhVien.getDiem() < 0 || sinhVien.getDiem()>10){
            throw new IllegalArgumentException("Vui long nhap diem tu 0 den 10");
        }
        if (sinhVien.getTuoi()>30 || sinhVien.getTuoi()<18){
            throw new IllegalArgumentException("Vui long nhap tuoi tu 18 den 30");
        }
        if (sinhVien.getTen() == null || sinhVien.getTen().isEmpty()){
            throw new IllegalArgumentException("Vui long nhap ten");
        }
        list.add(sinhVien);
        return true;
    }

    public boolean Sua(SinhVien sinhVien){
        int viChi = -1;
        for (int i =0; i< list.size();i++){
            if (list.get(i).getId().equals(sinhVien.getId())){
                viChi = i;
            }
        }
        if (sinhVien.getDiem() < 0 || sinhVien.getDiem()>10){
            throw new IllegalArgumentException("Vui long nhap diem tu 0 den 10");
        }
        if (sinhVien.getTen() == null || sinhVien.getTen().isEmpty()){
            throw new IllegalArgumentException("Vui long nhap ten");
        }
        if (sinhVien.getTen().matches("^[a-zA-Z\\s]+$")){
            throw new IllegalArgumentException("Ten ko dc chua so va ky tu");
        }
        if (viChi == -1){
            throw new IllegalArgumentException("Khong tim thay sv");
        }
        list.set(viChi, sinhVien);
        return true;
    }
}
