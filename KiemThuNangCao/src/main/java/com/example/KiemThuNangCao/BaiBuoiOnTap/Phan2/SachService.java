package com.example.KiemThuNangCao.BaiBuoiOnTap.Phan2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SachService {
    List<Sach> list;
    public SachService(){
        list = new ArrayList<>(Arrays.asList(
                new Sach("S1", "Sach 1", 12, "Tac Gia 1", 3),
                new Sach("S2", "Sach 2", 22, "Tac Gia 2", 5)
        ));
    }

    public Boolean Them(Sach sach){
        if (sach.getSoTrang()<1 || sach.getSoTrang()>50){
            throw new IllegalArgumentException("So trang phai tu 1 den 50");
        }
        if (!sach.getTen().matches("^[a-zA-Z0-9 ]+$")){
            throw new IllegalArgumentException("Ten sach khong duoc chua ky tu dac biet");
        }
        list.add(sach);
        return true;
    }

    public Boolean sua(Sach sach){
        int viChi = -1;
        if (sach.getSoTrang()<1 || sach.getSoTrang()>50){
            throw new IllegalArgumentException("So trang phai tu 1 den 50");
        };
        if (!sach.getTen().matches("^[a-zA-Z0-9 ]+$")){
            throw new IllegalArgumentException("Ten sach khong duoc chua ky tu dac biet");
        };
        for (int i = 0; i< list.size(); i++){
            if (list.get(i).getId().equals(sach.getId())){
                viChi = i;
            }
        }
        list.set(viChi, sach);
        return true;
    }
}
