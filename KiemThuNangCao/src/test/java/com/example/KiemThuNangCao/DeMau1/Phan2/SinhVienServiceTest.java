package com.example.KiemThuNangCao.DeMau1.Phan2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SinhVienServiceTest {
    SinhVienService sinhVienService;
    @BeforeEach
    public void setUp(){
        sinhVienService = new SinhVienService();
    }
//--------------2 cau check null
    @Test
    public void CheckSinhVienNull(){
        SinhVien sinhVien = null;
        assertThrows(IllegalArgumentException.class, () -> sinhVienService.Sua(sinhVien));
    }

    @Test
    public void CheckThongTinSinhVienTrong(){
        SinhVien sinhVien = new  SinhVien("", "", null, null, null, "");
        assertThrows(IllegalArgumentException.class, () -> sinhVienService.Sua(sinhVien));
    }

//    ------------- 5 cau sua theo bien va phan vung
    @Test
    public void SuaSinhVienDiemTrongKhoangHopLe(){
        SinhVien sinhVien = new  SinhVien("SV01", "Nguyen Van C", 28, 5f, 6, "CNTT");
        assertDoesNotThrow(() -> sinhVienService.Sua(sinhVien));
    }

    @Test
    public void SuaSinhVienDiemNgoaiKhoangHopLe_01(){
        SinhVien sinhVien = new  SinhVien("SV01", "Nguyen Van C", 28, -5f, 6, "CNTT");
        assertThrows(IllegalArgumentException.class, () -> sinhVienService.Sua(sinhVien));
    }

    @Test
    public void SuaSinhVienDiemNgoaiKhoangHopLe_02(){
        SinhVien sinhVien = new  SinhVien("SV01", "Nguyen Van C", 28, 15f, 6, "CNTT");
        assertThrows(IllegalArgumentException.class, () -> sinhVienService.Sua(sinhVien));
    }

    @Test
    public void SuaSinhVienDiemBienDuoi(){
        SinhVien sinhVien = new  SinhVien("SV01", "Nguyen Van C", 28, 0f, 6, "CNTT");
        assertDoesNotThrow(() -> sinhVienService.Sua(sinhVien));
    }

    @Test
    public void SuaSinhVienDiemBienTren(){
        SinhVien sinhVien = new  SinhVien("SV01", "Nguyen Van C", 28, 10f, 6, "CNTT");
        assertDoesNotThrow(() -> sinhVienService.Sua(sinhVien));
    }
}