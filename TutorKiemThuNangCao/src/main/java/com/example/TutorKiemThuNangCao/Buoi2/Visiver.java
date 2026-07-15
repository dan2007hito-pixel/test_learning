package com.example.TutorKiemThuNangCao.Buoi2;

public class Visiver {
    public Double Thuong(int a, int b){
        if(a<0 || a>50 || b<0 || b> 50){
            throw  new IllegalArgumentException("Vui long chi nhap so tu 0 den 50");
        }
        if (b == 0){
            throw new IllegalArgumentException("Khong the chi cho 0");
        }
        return (double) a/b;
    }


}
