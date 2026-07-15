package com.example.kiemthunangcaocuoimon;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SanPhamService {
    List<SanPham> list;
    public SanPhamService(){
        list = new ArrayList<>(Arrays.asList(
                new SanPham("Sp1", "San pham1", 1, 230f, 2,"Ban"),
                new SanPham("Sp2", "San pham2", 2, 330f, 4,"Ghe")
        ));
    }

    public void them(SanPham sanPham){
        if (sanPham == null){
            throw new IllegalArgumentException("San pham khong duoc rong");
        }
        if (sanPham.getSoLuong()<1 || sanPham.getSoLuong()>100){
            throw new IllegalArgumentException("So luong phai tu 1 den 100");
        }
        for (SanPham sanPham1 : list){
            if (sanPham.getMa().equals(sanPham1.getMa())){
                throw new IllegalArgumentException("Ma san pham khong duoc trung");
            }
        }
        list.add(sanPham);
    }
}
