package com.example.KiemThuNangCao;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class Lab2Test {
    private Lab2 lab2;
    @BeforeEach
    public void setUP(){
        lab2 = new Lab2();

    }

    @Test
    public void Bai1_Bien_1(){
        double result = lab2.KiemTraSoNguyen(50,50);
        double expected = 100;
        assertEquals(result, expected);
    }

    @Test
    public void Bai1_Bien_2(){
        double result = lab2.KiemTraSoNguyen(0,0);
        double expected = 0;
        assertEquals(result, expected);
    }
    @Test
    public void Bai1_CanBien_1(){
        assertThrows(IllegalArgumentException.class, ()-> lab2.KiemTraSoNguyen(51,51));
    }
    @Test
    public void Bai1_PhanVung_1(){
        assertThrows(IllegalArgumentException.class, ()-> lab2.KiemTraSoNguyen(-5,55));
    }

    @Test
    public void Bai1_PhanVung_2(){
        double result = lab2.KiemTraSoNguyen(5,45);
        double expected = 50;
        assertEquals(result, expected);
    }


    @Test
    public void Bai2_PhanVung_1(){
        double result = lab2.ChiaChoKhong(6,2);
        double exp = 3;
        assertEquals(result, exp);
    }

    @Test
    public void Bai2_PhanVung_2(){
        assertThrows(IllegalArgumentException.class, ()->lab2.ChiaChoKhong(55,-55));
    }

    @Test
    public void Bai2_Bien_1(){
        assertThrows(IllegalArgumentException.class, ()->lab2.ChiaChoKhong(0,0));
    }


    @Test
    public void Bai2_Bien_2(){
        double result = lab2.ChiaChoKhong(50,50);
        double exp = 1;
        assertEquals(result, exp);
    }

    @Test
    public void Bai2_CanBien_1(){
        assertThrows(IllegalArgumentException.class, ()->lab2.ChiaChoKhong(51,51));
    }

    @Test
    public void Bai3_Danhsachrong(){
        assertThrows(IllegalArgumentException.class, ()->lab2.TrungBinhCong(Arrays.asList() ));
    }

    @Test
    public void Bai3_Danhsach1so(){
        double result = lab2.TrungBinhCong(Arrays.asList(10.0));
        double exp = 10.0;
        assertEquals(result, exp);
    }

    @Test
    public void Bai3_Danhsachnhieuso_1(){
        double result = lab2.TrungBinhCong(Arrays.asList(10.0,4.0,4.5,1.5));
        double exp = 5.0;
        assertEquals(result, exp);
    }

    @Test
    public void Bai3_Danhsachnhieuso_2(){
        double result = lab2.TrungBinhCong(Arrays.asList(10.0,6.0));
        double exp = 8.0;
        assertEquals(result, exp);
    }
    @Test
    public void Bai3_Danhsachnhieuso_3(){
        double result = lab2.TrungBinhCong(Arrays.asList(10.0,8.0,0.0));
        double exp = 6.0;
        assertEquals(result, exp);
    }

    @Test
    void testGetElementAtIndex_ValidIndex_ReturnsValue() {
        List<Number> list = Arrays.asList(10, 20, 30);
        int result = lab2.GetElementAtIndex(list, 1);
        assertEquals(20, result);
    }

    @Test
    void testGetElementAtIndex_OutOfRange_ThrowsException() {
        List<Number> list = Arrays.asList(10, 20, 30);

        assertThrows(IndexOutOfBoundsException.class, () -> {
            lab2.GetElementAtIndex(list, 5);
        });
    }
}