package com.example.TutorKiemThuNangCao.Buoi4;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NhanVienServiceTest {
    NhanVienService nhanVienService;
    @BeforeEach
    void setUp(){
        nhanVienService = new NhanVienService();
    }

    @Test
    public void ThemNhanVien_PhanVungHopLe(){
        NhanVien nhanVien = new NhanVien("NV3", "Nhan vien 3", 19, 34d, "Phong ban 3");
        assertDoesNotThrow(() -> nhanVienService.Them(nhanVien));
    }

    @Test
    public void ThemNhanVien_PhanVungKhongHopLe(){
        NhanVien nhanVien = new NhanVien("NV3", "Nhan vien 3", 19, 150d, "Phong ban 3");
        assertThrows(IllegalArgumentException.class, () -> nhanVienService.Them(nhanVien));
    }

    @Test
    public void ThemNhanVien_BienDuoi(){
        NhanVien nhanVien = new NhanVien("NV3", "Nhan vien 3", 19, 0d, "Phong ban 3");
        assertDoesNotThrow(() -> nhanVienService.Them(nhanVien));
    }

    @Test
    public void ThemNhanVien_BienTren(){
        NhanVien nhanVien = new NhanVien("NV3", "Nhan vien 3", 19, 100d, "Phong ban 3");
        assertDoesNotThrow(() -> nhanVienService.Them(nhanVien));
    }

    @Test
    public void ThemNhanVien_nhanVienTrong(){
        NhanVien nhanVien = null;
        assertThrows(IllegalArgumentException.class, () -> nhanVienService.Them(nhanVien));
    }

}