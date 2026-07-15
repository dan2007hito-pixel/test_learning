package com.example.KiemThuNangCao.BaiBuoiOnTap.Phan1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Bai2Test {
    private Bai2 bai2;
    @BeforeEach
    public void Steup(){
        bai2 = new Bai2();
    }

    @Test
    public void RongTruong1(){
        assertThrows(NullPointerException.class, () -> bai2.GhepChuoi(null, "MMB"));
    }

    @Test
    public void Rong2Truong(){
        assertThrows(NullPointerException.class, () -> bai2.GhepChuoi(null, null));
    }

    @Test
    public void HopLe(){
        String exp = bai2.GhepChuoi("MMB","CMG");
        String an = "MMBCMG";
        assertEquals(exp, an);
    }


}