/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TheStreetLablel.dao;

import TheStreetLablel.model.SanPhamBanHang;
import TheStreetLablel.util.XQuery;
import java.util.List;

/**
 *
 * @author Admin
 */
public class GioHangDAO {
    String getAllSql = """
SELECT 
    sp.MaSanPham,
    sp.TenSanPham,
    sp.GiaBan,
    sp.MoTa,
    dg.LoaiDeGiay,
    xx.XuatXu,
    th.TenThuongHieu,
    kd.KieuDang,
    
    spct.MaSanPhamCT,
    spct.SoLuong,
    spct.TrangThai,
    ms.MauSac,
    sz.Size

FROM SanPham sp
JOIN SanPhamChiTiet spct ON sp.MaSanPham = spct.MaSanPham
JOIN DeGiay dg ON sp.MaDeGiay = dg.MaDeGiay
JOIN XuatXu xx ON sp.MaXuatXu = xx.MaXuatXu
JOIN ThuongHieu th ON sp.MaThuongHieu = th.MaThuongHieu
JOIN KieuDang kd ON sp.MaKieuDang = kd.MaKieuDang
JOIN MauSac ms ON spct.MaMauSac = ms.MaMauSac
JOIN Size sz ON spct.MaSize = sz.MaSize
                        """;
    String findByMa = """
                      SELECT 
                                               sp.MaSanPham,
                                               sp.TenSanPham,
                                               sp.GiaBan,
                                               sp.MoTa,
                                               dg.LoaiDeGiay,
                                               xx.XuatXu,
                                               th.TenThuongHieu,
                                               kd.KieuDang,
                                               
                                               spct.MaSanPhamCT,
                                               spct.SoLuong,
                                               spct.TrangThai,
                                               ms.MauSac,
                                               sz.Size
                                           
                                           FROM SanPham sp
                                           JOIN SanPhamChiTiet spct ON sp.MaSanPham = spct.MaSanPham
                                           JOIN DeGiay dg ON sp.MaDeGiay = dg.MaDeGiay
                                           JOIN XuatXu xx ON sp.MaXuatXu = xx.MaXuatXu
                                           JOIN ThuongHieu th ON sp.MaThuongHieu = th.MaThuongHieu
                                           JOIN KieuDang kd ON sp.MaKieuDang = kd.MaKieuDang
                                           JOIN MauSac ms ON spct.MaMauSac = ms.MaMauSac
                                           JOIN Size sz ON spct.MaSize = sz.MaSize
                     					  WHERE spct.MaSanPhamCT LIKE ?
                      """;
    
    public List<SanPhamBanHang> getAll(){
        return XQuery.getBeanList(SanPhamBanHang.class, getAllSql);
    }
    
    public List<SanPhamBanHang> findByMa(String MaSP){
        return XQuery.getBeanList(SanPhamBanHang.class, findByMa,"%"+MaSP+"%");
    }
}
