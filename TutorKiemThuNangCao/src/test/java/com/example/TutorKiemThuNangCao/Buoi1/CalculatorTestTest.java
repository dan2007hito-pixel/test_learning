package com.example.TutorKiemThuNangCao.Buoi1;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTestTest {
    @Test
    public void tong_1(){
        CalculatorTest calculatorTest = new CalculatorTest();
        int result = calculatorTest.Tong(2, 100);
        int exp = 102;
        assertEquals(result, exp);
    }
}