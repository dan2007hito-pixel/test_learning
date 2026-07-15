package com.example.KiemThuNangCao;

import java.util.List;

public class Lab2 {
    public double KiemTraSoNguyen(double so1, double so2){
        if(so1 != Math.floor(so1) || so2 != Math.floor(so2)){
            throw new IllegalArgumentException("Vui long chi nhap so nguyen");
        }
        if(so1<0 || so1 >50 || so2<0 || so2>50){
            throw new IllegalArgumentException("Vui long chi nhap so trong khoan tu 0 den 50");
        }
        return so1+so2;

    }

    public double ChiaChoKhong(int a, int b){
        if (b == 0){
            throw new IllegalArgumentException("Khong the chia cho 0");
        }
        if (a<0||a>50||b<0||b>50){
            throw new IllegalArgumentException("Vui long chi nhap so trong khoan tu 0 den 50");
        }
        return (double) a/b;

    }

    public double TrungBinhCong(List<Double> number){
        if (number==null || number.isEmpty()){
            throw  new IllegalArgumentException("Danh sach rong");
        }
        double tong = 0;
        for (int i = 0; i<number.size(); i++){
            tong = tong + number.get(i);
        }
        return (double) tong/number.size();
    }

    public int GetElementAtIndex(List<Number> list, int index) {
        return list.get(index).intValue();
    }
}
