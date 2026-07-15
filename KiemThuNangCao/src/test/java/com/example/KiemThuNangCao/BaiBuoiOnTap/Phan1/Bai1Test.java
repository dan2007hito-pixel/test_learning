package com.example.KiemThuNangCao.BaiBuoiOnTap.Phan1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Bai1Test {
    private Bai1 bai1;
    @BeforeEach
    public void SetUp(){
        bai1 = new Bai1();
    }

    @Test
    public void PhanVungHopLe(){
        float exp = bai1.tinhTrungBinhCong(5f,7f,9f);
        float an = 7;
        assertEquals(exp, an);
    }

    @Test
    public void PhanVungKhongHopLe(){
        assertThrows(IllegalArgumentException.class, () -> bai1.tinhTrungBinhCong(-2f, 12f, -5f));
    }

    @Test
    public void BienDuoi(){
        float exp = bai1.tinhTrungBinhCong(0f,0f,0f);
        float an = 0;
        assertEquals(exp, an);
    }

    @Test
    public void BienTren(){
        float exp = bai1.tinhTrungBinhCong(10f,10f,10f);
        float an = 10;
        assertEquals(exp, an);
    }

    @Test
    public void NgoaiLeChiaCho0(){
        assertThrows(IllegalArgumentException.class, () -> bai1.tinhTrungBinhCong(null, null, null));
    }



}