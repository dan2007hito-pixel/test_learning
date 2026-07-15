package com.example.KiemThuNangCao.BaiBuoiOnTap.Phan1;

public class Bai2 {
    public String GhepChuoi(String str1, String str2){
        if (str1 == null || str2 == null){
            throw new NullPointerException("Vui long nhap day du thong tin");
        }
        return str1 + str2;
    }
}
