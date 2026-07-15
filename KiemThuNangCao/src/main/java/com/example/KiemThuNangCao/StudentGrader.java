package com.example.KiemThuNangCao;

public class StudentGrader {
    public String XepLoai(int diem){
        if (diem < 0 || diem > 100){
            throw new IllegalArgumentException("Diem khong hop le");
        }
        if (diem <=40){
            return "F";
        }else if (diem<=60){
            return "D";
        }else if (diem<=70){
            return "C";
        }else if (diem<=80){
            return "B";
        }else {
            return "A";
        }
    }


}
