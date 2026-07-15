package com.example.KiemThuNangCao.Buoi3.Model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SanPham {
    private String id;
    private String maSanPham;
    private String tenSanPham;
    private Float gia;
    private String mauSac;
    private String kichThuoc;
    private Integer soLuong;

}
