package com.example.KiemThuNangCao;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentGraderTest {
    private StudentGrader grader;
    @BeforeEach
    public void setUP(){
        grader = new StudentGrader();

    }
    @Test
    public void grader_1(){
        String result = grader.XepLoai(35);
        String expected = "F";
        assertEquals(result, expected);
    }
    @Test
    public void grader_2(){
        String result = grader.XepLoai(55);
        String expected = "D";
        assertEquals(result, expected);
    }
    @Test
    public void grader_3(){
        String result = grader.XepLoai(63);
        String expected = "C";
        assertEquals(result, expected);
    }
    @Test
    public void grader_4(){
        String result = grader.XepLoai(71);
        String expected = "B";
        assertEquals(result, expected);
    }
    @Test
    public void grader_5(){
        String result = grader.XepLoai(99);
        String expected = "A";
        assertEquals(result, expected);
    }

    @Test
    public void test_diemam(){
        assertThrows(IllegalArgumentException.class, () -> grader.XepLoai(-1));
    }

    @Test
    public void test_diemcao(){
        assertThrows(IllegalArgumentException.class, () -> grader.XepLoai(111));
    }


}