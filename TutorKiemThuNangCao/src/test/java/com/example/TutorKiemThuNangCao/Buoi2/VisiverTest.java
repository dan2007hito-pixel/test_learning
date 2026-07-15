package com.example.TutorKiemThuNangCao.Buoi2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VisiverTest {
    private Visiver visiver;
    @BeforeEach
    public void Setup(){
        visiver = new Visiver();
    }

    @Test
    public void PhanVungHopLe(){
        double re = visiver.Thuong(45,9);
        double an = 5;
        assertEquals(re,an);
    }

    @Test
    public void PhanVungKhongHopLe_01(){
        assertThrows(IllegalArgumentException.class, () -> visiver.Thuong(-5, -10));
    }

    @Test
    public void PhanVungKhongHopLe_02(){
        assertThrows(IllegalArgumentException.class, () -> visiver.Thuong(110, 55));
    }





}