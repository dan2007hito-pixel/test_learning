package com.example.onkiemthunangcao.BaiOnTongHop;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Bai1Test {
    Bai1 bai1;
    @BeforeEach
    public void SetUp(){
        bai1 = new Bai1();
    }

    @Test
    public void mangNull(){
        assertThrows(IllegalArgumentException.class, () -> bai1.tongMangSoNguyen(null));
    }

    @Test
    public void mangNgoaiKhoanHopLe(){
        int[] arr ={2000, 3000};
        assertThrows(IllegalArgumentException.class, () -> bai1.tongMangSoNguyen(arr));
    }

    @Test
    public void mangHopLe(){
        int[] arr ={3, 4, 5, 6, 2};
        int exp = bai1.tongMangSoNguyen(arr);
        assertEquals(exp, 20);
    }

    @Test
    public void bienTren(){
        int[] arr ={100, 100, 100};
        int exp = bai1.tongMangSoNguyen(arr);
        assertEquals(exp, 300);
    }

    @Test
    public void bienDuoi(){
        int[] arr ={0, 0, 0};
        int exp = bai1.tongMangSoNguyen(arr);
        assertEquals(exp, 0);
    }

    @Test
    public void mangSoChanNull(){
        assertThrows(IllegalArgumentException.class, () -> bai1.tongSoChanTRangMang(null));
    }

    @Test
    public void mangNgoaiKhoanHopLeSoChan(){
        int[] arr ={2000, 3000};
        assertThrows(IllegalArgumentException.class, () -> bai1.tongSoChanTRangMang(arr));
    }

    @Test
    public void mangSoChanHopLe(){
        int[] arr ={3, 4, 5, 6, 2};
        int exp = bai1.tongSoChanTRangMang(arr);
        assertEquals(exp, 12);
    }

    @Test
    public void bienSoChanTren(){
        int[] arr ={100, 100, 100};
        int exp = bai1.tongMangSoNguyen(arr);
        assertEquals(exp, 300);
    }

    @Test
    public void bienSoChanDuoi(){
        int[] arr ={0, 0, 0};
        int exp = bai1.tongMangSoNguyen(arr);
        assertEquals(exp, 0);
    }

    @Test
    public void soNgoaiKhoangHopLe(){
        assertThrows(IllegalArgumentException.class, () -> bai1.kiemTraChanLE(1000));
    }

    @Test
    public void soChanKhoangHopLe(){
        assertTrue(bai1.kiemTraChanLE(50));
    }

    @Test
    public void soLeKhoangHopLe(){
        assertFalse(bai1.kiemTraChanLE(99));
    }

    @Test
    public void CheckChanLeBienTren(){
        assertTrue(bai1.kiemTraChanLE(100));
    }

    @Test
    public void CheckChanLeBienDuoi(){
        assertTrue(bai1.kiemTraChanLE(0));
    }

    @Test
    public void giaiThuaNgoaiKhoangHopLe_01(){
        assertThrows(IllegalArgumentException.class, () -> bai1.tinhGiaThua(40));
    }

    @Test
    public void giaiThuaNgoaiKhoangHopLe_02(){
        assertThrows(IllegalArgumentException.class, () -> bai1.tinhGiaThua(-3));
    }

    @Test
    public void giaiThuaTrongKhoangHopLe(){
        int exp = bai1.tinhGiaThua(3);
        assertEquals(exp, 6);
    }

    @Test
    public void giaiThuaBienDuoi(){
        int exp = bai1.tinhGiaThua(1);
        assertEquals(exp, 1);
    }

    @Test
    public void giaiThuaBienTren(){
        int exp = bai1.tinhGiaThua(30);
        assertEquals(exp, 1409286144);
    }









}