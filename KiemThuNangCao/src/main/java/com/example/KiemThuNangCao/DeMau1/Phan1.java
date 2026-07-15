package com.example.KiemThuNangCao.DeMau1;

public class Phan1 {
    public int TinhTongMangSoNguyen(int[] mang){
        if (mang == null){
            throw new IllegalArgumentException("Vui long nhập đầy đủ thông tin");
        }
        for (int so : mang){
            if (so<0 || so>1000){
                throw new IllegalArgumentException("Vui long nhập giá trị trong khoảng từ 0 đến 1000");
            }
        }
        int tong = 0;
        for (int so : mang){
            tong +=so;
        }
        return tong;
    }
}
