package com.example.kiemthunangcaocuoimon;

public class Phan1 {
    public int tinhTongCacSoLe(int n){
        if (n < 1 || n>1000){
            throw new IllegalArgumentException("So phai tu 1 den 1000");
        }
        int tong = 0;
        for (int i = 0; i <=n; i++){
            if (i%2!= 0){
                tong += i;
            }
        }
        return tong;
    }
}
