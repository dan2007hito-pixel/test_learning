package com.example.KiemThuNangCao.DeMau1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Phan1Test {
    Phan1 phan1;
    @BeforeEach
    public void setUp(){
        phan1 = new Phan1();
    }

    @Test
    public void Bai1MangTrongKhoangHopLe(){
        int [] arr = {1,2,3,4,5};
        int exp = phan1.TinhTongMangSoNguyen(arr);
        assertEquals(exp, 15);
    }

    @Test
    public void Bai1MangNgoaiKhoangHopLe_01(){
        int [] arr = {2000, 3000, 4000};
        assertThrows(IllegalArgumentException.class, () -> phan1.TinhTongMangSoNguyen(arr));
    }

    @Test
    public void Bai1MangNgoaiKhoangHopLe_02(){
        int [] arr = {-2, -3, -4};
        assertThrows(IllegalArgumentException.class, () -> phan1.TinhTongMangSoNguyen(arr));
    }

    @Test
    public void Bai1BienDuoi(){
        int [] arr = {0,0,0};
        int exp = phan1.TinhTongMangSoNguyen(arr);
        assertEquals(exp, 0);
    }

    @Test
    public void Bai1BienTren(){
        int [] arr = {1000,1000,1000};
        int exp = phan1.TinhTongMangSoNguyen(arr);
        assertEquals(exp, 3000);
    }


}