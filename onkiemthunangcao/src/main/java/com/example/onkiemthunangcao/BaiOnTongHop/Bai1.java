package com.example.onkiemthunangcao.BaiOnTongHop;

import org.openqa.selenium.WebDriver;

public class Bai1 {
    public int tongMangSoNguyen(int[] arr){
        if (arr == null){
            throw  new IllegalArgumentException("Mang khong duoc rong");
        }
        for (int so : arr){
            if (so<0 || so>100){
                throw new IllegalArgumentException("So trong mang phai tu 0 den 100");
            }
        }
        int tong = 0;
        for (int so : arr){
            tong +=so;
        }
        return tong;
    }

    public int tongSoChanTRangMang(int[] arr){
        if (arr == null){
            throw new IllegalArgumentException("Mang khong duoc rong");
        }
        for (int so : arr){
            if (so<0 || so>100){
                throw new IllegalArgumentException("So trong mang phai tu 0 den 100");
            }
        }
        int tong = 0;
        for (int i : arr){
            if (i%2 ==0){
                tong +=i;
            }
        }
        return tong;
    }

    public Boolean kiemTraChanLE(int a){
        if (a<0 || a>100){
            throw new IllegalArgumentException("So phai tu 0 den 100");
        }
        if (a%2 == 0){
            return true;
        }else {
            return false;
        }
    }

    public int tinhGiaThua(int a){
        if (a<=0 || a>30){
            throw new IllegalArgumentException("So phai tu 1 den 30");
        }
        int tich = 1;
        for (int i = 1; i<=a; i++){
            tich = tich*i;
        }
        return tich;
    }


}
