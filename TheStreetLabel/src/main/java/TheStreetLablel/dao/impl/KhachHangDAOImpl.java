/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TheStreetLablel.dao.impl;



import TheStreetLablel.dao.KhachHangDAO;
import TheStreetLablel.model.khachhang.khachHang;
import TheStreetLablel.util.XJdbc;
import TheStreetLablel.util.XQuery;

import java.util.List;

/**
 *
 * @author Admin
 */
public class KhachHangDAOImpl implements KhachHangDAO {

    String findAll = """
                 SELECT *
                 FROM KHACHANG
                 """;
    String create = """
                    INSERT INTO [dbo].[KHACHANG]
                                                   ([MaKhachHang]
                                                   ,[TenKhachHang]
                                                   ,[GioiTinh]
                                                   ,[SoDienThoai]
                                                   ,[Email]
                                                   ,[TrangThai])
                                             VALUES
                                                   (?,?,?,?,?,?)
                    """;
    String update = """
                    UPDATE [dbo].[KHACHANG]
                                           SET [TenKhachHang] = ?
                                              ,[GioiTinh] = ?
                                              ,[SoDienThoai] = ?
                                              ,[Email] = ?
                                              ,[TrangThai]=?
                                         WHERE [MaKhachHang] = ?
                    """;
    String deleteByMa = """
                        DELETE FROM [dbo].[KHACHANG]
                                                 WHERE [MaKhachHang]=?
                        """;
    String findById = """
                     SELECT *
                                           FROM [dbo].[KHACHANG]
                                           WHERE [TenKhachHang] LIKE ?
                                           OR [SoDienThoai] = ?
                     """;
    String getMaMax = """
                    SELECT TOP 1 [MaKhachHang]
                          ,[TenKhachHang]
                          ,[GioiTinh]
                          ,[SoDienThoai]
                          ,[Email]
                          ,[TrangThai]
                      FROM [The_Street_Label].[dbo].[KHACHANG]
                      order by [MaKhachHang] desc
                    """;
    
    String getKhachHangConHD = """
                                                    SELECT *
                                                                          FROM [dbo].[KHACHANG]
                                                                          WHERE TrangThai = 1
                               """;

    @Override
    public List<khachHang> findAll() {
        return XQuery.getBeanList(khachHang.class, findAll);
    }

    @Override
    public khachHang create(khachHang entity) {
        Object[] values = {
            entity.getMaKhachHang(),
            entity.getTenKhachHang(),
            entity.isGioiTinh(),
            entity.getSoDienThoai(),
            entity.getEmail(),
            entity.isTrangThai()
        };
        XJdbc.executeUpdate(create, values);
        return entity;
    }

    @Override
    public void update(khachHang entity) {
        Object[] values = {
            entity.getTenKhachHang(),
            entity.isGioiTinh(),
            entity.getSoDienThoai(),
            entity.getEmail(),
            entity.isTrangThai(),
            entity.getMaKhachHang()
        };
        XJdbc.executeUpdate(update, values);
    }

    @Override
    public void deleteById(String ma) {
        XJdbc.executeUpdate(deleteByMa, ma);
    }


    public khachHang getMaMax() {
        return XQuery.getSingleBean(khachHang.class, getMaMax);
    }

    public List<khachHang> search(String ma) {
        return XQuery.getBeanList(khachHang.class, findById, "%" + ma + "%", ma);
    }

    @Override
    public List<khachHang> findById(String ma) {
        return XQuery.getBeanList(khachHang.class, findById, "%" + ma + "%", ma);
    }

    public List<khachHang> getKhachHangConHD() {
        return XQuery.getBeanList(khachHang.class, getKhachHangConHD);
    }

}
