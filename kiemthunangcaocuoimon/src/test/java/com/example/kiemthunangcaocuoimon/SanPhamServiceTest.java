package com.example.kiemthunangcaocuoimon;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SanPhamServiceTest {
    SanPhamService sanPhamService;
    @BeforeEach
    public void setUp(){
        sanPhamService = new SanPhamService();
    }

    @Test
    public void thamSanPham_SanPhamNull(){
        assertThrows(IllegalArgumentException.class, () -> sanPhamService.them(null));
    }

    @Test
    public void themSanPham_SoLuongNgoaiPhanVungHopLe_01(){
        SanPham sanPham = new SanPham("Sp3", "San pham3", 2, 330f, -4,"Ghe");
        assertThrows(IllegalArgumentException.class, () -> sanPhamService.them(sanPham));
    }

    @Test
    public void themSanPham_SoLuongNgoaiPhanVungHopLe_02(){
        SanPham sanPham = new SanPham("Sp4", "San pham4", 2, 330f, 150,"Ghe");
        assertThrows(IllegalArgumentException.class, () -> sanPhamService.them(sanPham));
    }

    @Test
    public void themSanPham_SoLuongTrongPhanVungHopLe(){
        SanPham sanPham = new SanPham("Sp5", "San pham5", 2, 320f, 10,"Ghe");
        assertDoesNotThrow(() -> sanPhamService.them(sanPham));
    }

    @Test
    public void themSanPham_SoLuongTaiBienDuoi(){
        SanPham sanPham = new SanPham("Sp6", "San pham6", 2, 320f, 1,"Ghe");
        assertDoesNotThrow(() -> sanPhamService.them(sanPham));
    }

    @Test
    public void themSanPham_SoLuongTaiBienTren(){
        SanPham sanPham = new SanPham("Sp7", "San pham7", 2, 320f, 100,"Ghe");
        assertDoesNotThrow(() -> sanPhamService.them(sanPham));
    }

    @Test
    public void themSanPham_TRungMa(){
        SanPham sanPham = new SanPham("Sp2", "San pham3", 2, 330f, -4,"Ghe");
        assertThrows(IllegalArgumentException.class, () -> sanPhamService.them(sanPham));
    }


}