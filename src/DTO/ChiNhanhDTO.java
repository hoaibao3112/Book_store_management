/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DTO;

public class ChiNhanhDTO {
    private String maChiNhanh;     // Mã chi nhánh (PK)
    private String tenChiNhanh;    // Tên chi nhánh
    private String diaChi;         // Địa chỉ
    private String soDienThoai;    // Số điện thoại

    // Constructor mặc định
    public ChiNhanhDTO() {}

    // Constructor đầy đủ
    public ChiNhanhDTO(String maChiNhanh, String tenChiNhanh, String diaChi, String soDienThoai) {
        this.maChiNhanh = maChiNhanh;
        this.tenChiNhanh = tenChiNhanh;
        this.diaChi = diaChi;
        this.soDienThoai = soDienThoai;
    }

    // Getters và Setters
    public String getMaChiNhanh() {
        return maChiNhanh;
    }

    public void setMaChiNhanh(String maChiNhanh) {
        this.maChiNhanh = maChiNhanh;
    }

    public String getTenChiNhanh() {
        return tenChiNhanh;
    }

    public void setTenChiNhanh(String tenChiNhanh) {
        this.tenChiNhanh = tenChiNhanh;
    }

    public String getDiaChi() {
        return diaChi;
    }

    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }

    public String getSoDienThoai() {
        return soDienThoai;
    }

    public void setSoDienThoai(String soDienThoai) {
        this.soDienThoai = soDienThoai;
    }

    @Override
    public String toString() {
        return "ChiNhanhDTO{" +
                "maChiNhanh='" + maChiNhanh + '\'' +
                ", tenChiNhanh='" + tenChiNhanh + '\'' +
                ", diaChi='" + diaChi + '\'' +
                ", soDienThoai='" + soDienThoai + '\'' +
                '}';
    }
}

