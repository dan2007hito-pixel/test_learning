package com.example.TutorKiemThuNangCao.Buoi4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class NhanVienService {
    List<NhanVien> list;
    public NhanVienService(){
        list = new ArrayList<>(Arrays.asList(
                new NhanVien("NV1", "Nhan vien 1", 18, 34d, "Phong ban 1"),
                new NhanVien("NV2", "Nhan vien 2", 28, 24d, "Phong ban 2")
        ));
    }

    public void Them(NhanVien nhanVien){
        if (nhanVien == null){
            throw new IllegalArgumentException("Nhan vien khong duoc de trong");
        }
        if (nhanVien.getLuong()<0 || nhanVien.getLuong()>100){
            throw new IllegalArgumentException("luong phai lon hon 0 va nho hon 100 trieu");
        }
        list.add(nhanVien);
    }
}
