package com.example.phamngocanhkhoibai1lab8;

public class MonAn {
    private final String ten;
    private final String moTa;
    private final String gia;
    private final int hinh; // id resource drawable

    public MonAn(String ten, String moTa, String gia, int hinh) {
        this.ten = ten;
        this.moTa = moTa;
        this.gia = gia;
        this.hinh = hinh;
    }

    public String getTen() {
        return ten;
    }

    public String getMoTa() {
        return moTa;
    }

    public String getGia() {
        return gia;
    }

    public int getHinh() {
        return hinh;
    }
}


