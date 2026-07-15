package com.example.kiemthunangcaocuoimon;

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
    public void tongCacSoLe_NgoaiPhanVungHopLe_01(){
        assertThrows(IllegalArgumentException.class, () -> phan1.tinhTongCacSoLe(1200));
    }

    @Test
    public void tongCacSoLe_NgoaiPhanVungHopLe_02(){
        assertThrows(IllegalArgumentException.class, () -> phan1.tinhTongCacSoLe(0));
    }

    @Test
    public void tongCacSoLe_TrongVungHopLe(){
        int exp = phan1.tinhTongCacSoLe(50);
        assertEquals(exp,625);
    }

    @Test
    public void tongCacSoLe_BienDuoi(){
        int exp = phan1.tinhTongCacSoLe(1);
        assertEquals(exp,1);
    }

    @Test
    public void tongCacSoLe_BienTren(){
        int exp = phan1.tinhTongCacSoLe(1000);
        assertEquals(exp,250000);
    }





}