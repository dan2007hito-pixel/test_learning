package com.example.KiemThuNangCao.Buoi3.Service;

import com.example.KiemThuNangCao.Buoi3.Model.SanPham;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SanPhamService {
    private List<SanPham> sanPhamList = null;
    public SanPhamService(){
        sanPhamList = new ArrayList<>(Arrays.asList(
           new SanPham("Sp1","SP1","San pham 1",23f,"Den","M",3),
           new SanPham("Sp2","SP2","San pham 2",50f,"Do","N",15)
        ));
    }

    public void ThemSanPham(SanPham sanPham){
        if (sanPham.getSoLuong()<0||sanPham.getSoLuong()>100){
            throw new IllegalArgumentException("Vui long nhap so luong trong khoang hop le tu 0 den 100");
        }
        sanPhamList.add(sanPham);
    }

    public SanPham getOne(String ma){
        for (SanPham sanPham : sanPhamList){
            if (sanPham.getMaSanPham().equals(ma)){
                return sanPham;
            }
        }
        return null;
    }

    public void SuaSanPham(SanPham sanPham){
        if (sanPham == null || sanPham.getMaSanPham() == null) {
            throw new IllegalArgumentException("Sản phẩm không hợp lệ");
        }
        if (!sanPham.getMaSanPham().startsWith("SP")) {
            throw new IllegalArgumentException("Mã sản phẩm phải bắt đầu bằng SP");
        }
        int Vichi = -1;
        for (int i =0; i< sanPhamList.size(); i++){
            if (sanPhamList.get(i).getMaSanPham().equals(sanPham.getMaSanPham())){
                Vichi = i;
            }
        }
        if (Vichi == -1) {
            throw new IllegalArgumentException("Không tìm thấy sản phẩm để sửa");
        }

        for (SanPham sp : sanPhamList) {
            if (!sp.getId().equals(sanPham.getId()) &&
                    sp.getMaSanPham().equalsIgnoreCase(sanPham.getMaSanPham())) {
                throw new IllegalArgumentException("Mã sản phẩm phải là duy nhất");
            }
        }

        sanPhamList.set(Vichi, sanPham);
    }
    public void XoaSanPham(String id){
        sanPhamList.removeIf(sanPham -> sanPham.getId().equals(id));
    }


}
