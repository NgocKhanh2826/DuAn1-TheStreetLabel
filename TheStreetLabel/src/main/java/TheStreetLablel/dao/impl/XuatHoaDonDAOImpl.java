/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TheStreetLablel.dao.impl;

import TheStreetLablel.model.XuatHoaDon;
import TheStreetLablel.util.XQuery;
import java.util.List;

/**
 *
 * @author Admin
 */
public class XuatHoaDonDAOImpl {
        
    String XuatHoaDon = """
                       SELECT 
                            sp.TenSanPham AS MatHang,
                            hdct.DonGia AS DonGia,
                            hdct.TongSoLuongSP AS SoLuong,
                            (hdct.DonGia * hdct.TongSoLuongSP) AS ThanhTien,
							HD.MaKhachHang AS MaKhachHang,
							KH.TenKhachHang AS TenKhachHang,
							KH.SoDienThoai AS SoDienThoai,
							HD.SoTienTamTinh AS SoTienTamTinh,
							HD.SoTienDuocGiam AS SoTienDuocGiam,
							HD.SoTienSauKhiGiam AS SoTienSauKhiGiam
                        FROM HOADONCHITIET hdct
                        JOIN SanPhamChiTiet spct ON hdct.MaSanPhamCT = spct.MaSanPhamCT
                        JOIN SanPham sp ON spct.MaSanPham = sp.MaSanPham
						JOIN HOADON HD ON HD.MaHoaDon = hdct.MaHoaDon
						JOIN KHACHANG KH ON KH.MaKhachHang = HD.MaKhachHang
                        WHERE hdct.MaHoaDon = ?
                        """;
        
    public List<XuatHoaDon> InHoaDon(String maHD){
      return  XQuery.getBeanList(XuatHoaDon.class, XuatHoaDon, maHD); 
    }
}
