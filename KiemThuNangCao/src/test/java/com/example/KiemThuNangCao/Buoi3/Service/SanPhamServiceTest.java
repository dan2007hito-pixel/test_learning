package com.example.KiemThuNangCao.Buoi3.Service;

import com.example.KiemThuNangCao.Buoi3.Model.SanPham;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SanPhamServiceTest {
    private SanPhamService sanPhamService;
    @BeforeEach
    public void SetUp(){
        sanPhamService = new SanPhamService();
    }

    @Test
    public void ThemSanPham_CanBienMin_01(){
        SanPham sanPham = new SanPham("Sp3","SP3","San pham 3",93f,"Den","M",-1);
        assertThrows(IllegalArgumentException.class, ()->sanPhamService.ThemSanPham(sanPham));
    }

    @Test
    public void ThemSanPham_CanBienMin_02(){
        SanPham sanPham = new SanPham("Sp4","SP4","San pham 4",93f,"Den","M",1);
        assertDoesNotThrow(()->sanPhamService.ThemSanPham(sanPham));
    }

    @Test
    public void ThemSanPham_BienMin_03(){
        SanPham sanPham = new SanPham("Sp5","SP5","San pham 5",93f,"Den","M",0);
        assertDoesNotThrow(()->sanPhamService.ThemSanPham(sanPham));
    }

    @Test
    public void ThemSanPham_BienMax_04(){
        SanPham sanPham = new SanPham("Sp6","SP6","San pham 6",93f,"Den","M",100);
        assertDoesNotThrow(() -> sanPhamService.ThemSanPham(sanPham));
    }

    @Test
    public void ThemSanPham_CanBienMax_05(){
        SanPham sanPham = new SanPham("Sp7","SP7","San pham 7",93f,"Den","M",99);
        assertDoesNotThrow(() -> sanPhamService.ThemSanPham(sanPham));
    }

    @Test
    public void ThemSanPham_CanBienMax_06(){
        SanPham sanPham = new SanPham("Sp8","SP8","San pham 8",93f,"Den","M",101);
        assertThrows(IllegalArgumentException.class,() -> sanPhamService.ThemSanPham(sanPham) );
    }

    @Test
    public void SuaSanPham_DoanLoi_01(){
        SanPham sanPham = new SanPham("Sp1","GG1","San pham gg",23f,"Denn","Mmb",3);
        assertThrows(IllegalArgumentException.class, ()-> sanPhamService.SuaSanPham(sanPham));
    }

    @Test
    public void SuaSanPham_DoanLoi_02(){
        SanPham sanPham = new SanPham("Sp1",null,"San pham gg",23f,"Denn","Mmb",3);
        assertThrows(IllegalArgumentException.class, ()-> sanPhamService.SuaSanPham(sanPham));
    }

    @Test
    public void SuaSanPham_DoanLoi_03(){
        SanPham sanPham = new SanPham();
        assertThrows(IllegalArgumentException.class, ()-> sanPhamService.SuaSanPham(sanPham));
    }

    @Test
    public void SuaSanPham_DoanLoi_04(){
        SanPham sanPham = new SanPham("Sp1","SP222","San pham gg",23f,"Denn","Mmb",3);
        assertThrows(IllegalArgumentException.class, ()-> sanPhamService.SuaSanPham(sanPham));
    }


    @Test
    public void SuaSanPham_DoanLoi_05(){
        SanPham sanPham = new SanPham("Sp1","SP2","San pham gg",23f,"Denn","Mmb",3);
        assertThrows(IllegalArgumentException.class, ()-> sanPhamService.SuaSanPham(sanPham));
    }

}