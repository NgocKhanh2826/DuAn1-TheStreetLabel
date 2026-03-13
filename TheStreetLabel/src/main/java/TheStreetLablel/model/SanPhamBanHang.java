/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TheStreetLablel.model;

import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 *
 * @author Admin
 */
@Data
@NoArgsConstructor
@AllArgsConstructor

public class SanPhamBanHang {
    private String MaSanPham;
    private String TenSanPham;
    private BigDecimal GiaBan;
    private String Mota;
    private String LoaiDeGiay;
    private String XuatXu;
    private String TenThuongHieu;
    private String KieuDang;
    private String MaSanPhamCT;    
    private Integer SoLuong;
    private boolean TrangThai;
    private String MauSac;
    private String Size;
    
//    sp.MaSanPham,
//    sp.TenSanPham,
//    sp.GiaBan,
//    sp.MoTa,
//    dg.LoaiDeGiay,
//    xx.XuatXu,
//    th.TenThuongHieu,
//    kd.KieuDang,
//    
//    spct.MaSanPhamCT,
//    spct.SoLuong,
//    spct.TrangThai AS TrangThaiChiTiet,
//    ms.MauSac,
//    sz.Size
}
