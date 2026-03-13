/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TheStreetLablel.dao.impl;

import TheStreetLablel.dao.HoaDonDAO;
import TheStreetLablel.model.XuatHoaDon;
import TheStreetLablel.model.hoadon.HoaDon;
import TheStreetLablel.util.XJdbc;
import TheStreetLablel.util.XQuery;
import java.util.List;

/**
 *
 * @author Admin
 */
public class HoaDonDAOImpl implements HoaDonDAO{

       String CreateSql = """
INSERT INTO [dbo].[HOADON]
           ([MaHoaDon]
           ,[NgayMua]
           ,[SoTienTamTinh]
           ,[SoTienDuocGiam]
           ,[SoTienSauKhiGiam]
           ,[TrangThai]
           ,[MaGiamGia]
           ,[MaNhanVien]
           ,[MaKhachHang])
     VALUES
           (?,?,?,?,?,?,?,?,?)
                       """;
    
    String UpdateSql = """
UPDATE [dbo].[HOADON]
   SET 
      [TrangThai] = ?
 WHERE [MaHoaDon] = ?
                       """;
    
    String DeleteSql = """
DELETE FROM HOADONCHITIET
                       WHERE MaHoaDon = ?
                       
                       DELETE FROM [dbo].[HOADON]
                       WHERE MaHoaDon = ?
                       """;
    String findAllSql = """
SELECT [MaHoaDon]
      ,[NgayMua]
      ,[SoTienTamTinh]
      ,[SoTienDuocGiam]
      ,[SoTienSauKhiGiam]
      ,[TrangThai]
      ,[MaGiamGia]
      ,[MaNhanVien]
      ,[MaKhachHang]
  FROM [The_Street_Label].[dbo].[HOADON]
                       
                     """;
    String findById = """
                       SELECT [MaHoaDon]
                           ,[DonGia]
                           ,[TongSoLuongSP]
                           ,[TongSoTien]
                           ,[TrangThai]
                           ,[MaGiamGia]
                           ,[MaNhanVien]
                           ,[MaKhachHang]
                       FROM [The_Street_Label].[dbo].[HOADON]
                      Where [MaHoaDon] = ?
                      """;
    String getMaMax = """
                     SELECT TOP 1 [MaHoaDon]
                            ,[NgayMua]
                            ,[SoTienTamTinh]
                            ,[SoTienDuocGiam]
                            ,[SoTienSauKhiGiam]
                            ,[TrangThai]
                            ,[MaGiamGia]
                            ,[MaNhanVien]
                            ,[MaKhachHang]
                        FROM [dbo].[HOADON]
                            ORDER BY MaHoaDon DESC
                   
                      """;
    String getHDChuaTT = """
                         SELECT [MaHoaDon]
                               ,[NgayMua]
                               ,[SoTienTamTinh]
                               ,[SoTienDuocGiam]
                               ,[SoTienSauKhiGiam]
                               ,[TrangThai]
                               ,[MaGiamGia]
                               ,[MaNhanVien]
                               ,[MaKhachHang]
                           FROM [The_Street_Label].[dbo].[HOADON]
                           WHERE TrangThai = 0
                         """;
    String updateStatus = """
                          UPDATE [dbo].[HOADON]
                             SET 
                                 [TrangThai] = ?
                          
                           WHERE [MaHoaDon] = ?
                          """;
    
    String checkHD = """
                     SELECT [MaHoaDon]
                           ,[NgayMua]
                           ,[SoTienTamTinh]
                           ,[SoTienDuocGiam]
                           ,[SoTienSauKhiGiam]
                           ,[TrangThai]
                           ,[MaGiamGia]
                           ,[MaNhanVien]
                           ,[MaKhachHang]
                       FROM [dbo].[HOADON]
                       WHERE MaHoaDon = ?
                     """;

    @Override
    public HoaDon create(HoaDon entity) {
        Object[] value = {
          entity.getMaHoaDon(),
            entity.getNgayMua(),
            entity.getSoTienTamTinh(),
            entity.getSoTienDuocGiam(),
            entity.getSoTienSauKhiGiam(),
            entity.getTrangThai(),
            entity.getMaGiamGia(),
            entity.getMaNhanVien(),
            entity.getMaKhachHang()
        };
        XJdbc.executeUpdate(CreateSql, value);
        return  entity;
    }

    @Override
    public void update(HoaDon entity) {
          Object[] value = {
            entity.getTrangThai(),
            entity.getMaHoaDon()
        };
        XJdbc.executeUpdate(UpdateSql, value);
    }

    @Override
    public void deleteById(String id) {
        Object[] values = {id, id};
        XJdbc.executeUpdate(DeleteSql, values);
    }

    @Override
    public List<HoaDon> findAll() {
        return XQuery.getBeanList(HoaDon.class, findAllSql);
    }

    @Override
    public List<HoaDon> findById(String id) {
        return XQuery.getBeanList(HoaDon.class, findById, id);
    }
    
    public HoaDon getMaMax() {
        return XQuery.getSingleBean(HoaDon.class, getMaMax);
    }
    
    public List<HoaDon> getHDChuaTT(){
        return XQuery.getBeanList(HoaDon.class, getHDChuaTT);
    }
     
    public void updateStatus(String maHD, boolean trangThai){
        Object[] values = {
            trangThai,
            maHD
        };
        XJdbc.executeUpdate(updateStatus, values);
                
    }
    
    public HoaDon checkHD(String maHD){
        return XQuery.getSingleBean(HoaDon.class, checkHD, maHD);
    }

}
