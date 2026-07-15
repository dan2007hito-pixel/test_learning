package com.example.KiemThuNangCao.BaiBuoiOnTap.Phan1;

public class Bai1 {
    public float tinhTrungBinhCong(Float toan, Float ly, Float hoa){
        float tong = 0;
        int dem = 0;
        if (toan!= null && (toan<0 || toan>10) || ly!= null && (ly<0 || ly>10) || hoa!= null && (hoa<0 || hoa>10)){
            throw new IllegalArgumentException("Vui long nhap diem trong khoan hop le tu 0 den 10");
        };
        if (toan!=null && toan>=0 && toan<=10){
            tong+= toan;
            dem ++;
        };
        if (ly!=null && ly>=0 && ly<=10){
            tong+= ly;
            dem ++;
        };
        if (hoa!=null && hoa>=0 && hoa<=10){
            tong+= hoa;
            dem ++;
        };
        if (dem == 0){
            throw new IllegalArgumentException("Vui long nhap day du thong tin");
        }
        return tong/dem;
    }
}
