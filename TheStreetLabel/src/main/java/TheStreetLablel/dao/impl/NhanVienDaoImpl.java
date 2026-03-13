/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TheStreetLablel.dao.impl;

import TheStreetLablel.dao.NhanVienDao;
import TheStreetLablel.model.nhanvien.NhanVienEntity;


import TheStreetLablel.util.XJdbc;
import TheStreetLablel.util.XQuery;
import java.util.List;

/**
 *
 * @author DLC
 */
public class NhanVienDaoImpl implements NhanVienDao {

    String findAll = """
    SELECT 
        MaNhanVien AS maNhanVien,
        HoTenNhanVien AS hoTenNhanVien,
        GioiTinh AS gioiTinh,
        NgaySinh AS ngaySinh,
        SoDienThoai AS soDienThoai,
        Email AS email,
        TrangThai AS trangThai,
        ChucVu AS chucVu,
        MaQL AS MaQL
    FROM NhanVien
""";

    String create = """
 INSERT INTO [dbo].[NHANVIEN]
                                   ([MaNhanVien]
                                   ,[HoTenNhanVien]
                                   ,[GioiTinh]
                                   ,[NgaySinh]
                                   ,[SoDienThoai]
                                   ,[Email]
                                   ,[TrangThai]
                                   ,[ChucVu]
                                   ,[MaQL])
                             VALUES
                                   (?,?,?,?,?,?,?,?,?)
                        """;
    String update = """
                        UPDATE NhanVien
                        SET 
                        HoTenNhanVien = ?,
                        GioiTinh = ?,
                        NgaySinh = ?,
                        SoDienThoai = ?,
                        Email = ?,
                        TrangThai = ?,
                        ChucVu = ?,
                        MaQL = ?
                        WHERE MaNhanVien = ?


                        """;
    String deleteByMa = """
                            DELETE FROM NHANVIEN
                            WHERE MaNhanVien = ?
                            """;
    String findById = """
                          SELECT 
                                  MaNhanVien AS maNhanVien,
                                  HoTenNhanVien AS hoTenNhanVien,
                                  GioiTinh AS gioiTinh,
                                  NgaySinh AS ngaySinh,
                                  SoDienThoai AS soDienThoai,
                                  Email AS email,
                                  TrangThai AS trangThai,
                                  ChucVu AS chucVu,
                                  MaQL AS MaQL
                              FROM NhanVien
                          WHERE MaNhanVien = ?
                          """;
    String findByMaQL = """
                          SELECT 
                                  MaNhanVien AS maNhanVien,
                                  HoTenNhanVien AS hoTenNhanVien,
                                  GioiTinh AS gioiTinh,
                                  NgaySinh AS ngaySinh,
                                  SoDienThoai AS soDienThoai,
                                  Email AS email,
                                  TrangThai AS trangThai,
                                  ChucVu AS chucVu,
                                  MaQL AS MaQL
                              FROM NhanVien
                          WHERE MaQL = ?
                          """;
    String getMaMax = """
                      SELECT TOP 1 [MaNhanVien]
                            ,[HoTenNhanVien]
                            ,[GioiTinh]
                            ,[NgaySinh]
                            ,[SoDienThoai]
                            ,[Email]
                            ,[TrangThai]
                            ,[ChucVu]
                            ,[MaQL]
                        FROM [The_Street_Label].[dbo].[NHANVIEN]
                        order by MaNhanVien desc
                      """;
    String SearchByMa = """
                          SELECT 
                                   MaNhanVien AS maNhanVien,
                                          HoTenNhanVien AS hoTenNhanVien,
                                          GioiTinh AS gioiTinh,
                                          NgaySinh AS ngaySinh,
                                          SoDienThoai AS soDienThoai,
                                          Email AS email,
                                          TrangThai AS trangThai,
                                          ChucVu AS chucVu,
                                          MaQL AS MaQL
                              FROM NhanVien
                          WHERE MaNhanVien = ? or hoTenNhanVien like ? or soDienThoai = ? or Email like ?
                          """;

    

    public List<NhanVienEntity> fillterboloc(String TrangThai, String ChucVu) {
        String fillterboloc = """
                           SELECT 
                                                             MaNhanVien AS maNhanVien,
                                                             HoTenNhanVien AS hoTenNhanVien,
                                                             GioiTinh AS gioiTinh,
                                                             NgaySinh AS ngaySinh,
                                                             SoDienThoai AS soDienThoai,
                                                             Email AS email,
                                                             TrangThai AS trangThai,
                                                             ChucVu AS chucVu,
                                                             MaQL AS MaQL
                                                         FROM NhanVien
                                                     WHERE 1 = 1
                           """;
        List<Object> params = new java.util.ArrayList<>();
        if (TrangThai != null && !TrangThai.trim().isEmpty() && !"Tất cả".equalsIgnoreCase(TrangThai)) {
            fillterboloc += " AND TrangThai = ?";
            boolean trangThai = "Đang làm".equalsIgnoreCase(TrangThai.trim());
            params.add(trangThai);
        }
        
        if (ChucVu != null && !ChucVu.trim().isEmpty() && !"Tất cả".equalsIgnoreCase(ChucVu)) {
            fillterboloc += " AND ChucVu = ?";
            params.add(ChucVu);
        }
        return XQuery.getBeanList(NhanVienEntity.class, fillterboloc, params.toArray());
    }

    @Override
    public NhanVienEntity create(NhanVienEntity entity) {
        Object[] values = {
            entity.getMaNhanVien(),
            entity.getHoTenNhanVien(),
            entity.getGioiTinh(),
            entity.getNgaySinh(),
            entity.getSoDienThoai(),
            entity.getEmail(),
            entity.getTrangThai(),
            entity.getChucVu(),
            entity.getMaQL()
        };
        XJdbc.executeUpdate(create, values);
        return entity;
    }

    @Override
    public void update(NhanVienEntity entity) {
        Object[] values = {
            entity.getHoTenNhanVien(),
            entity.getGioiTinh(),
            entity.getNgaySinh(),
            entity.getSoDienThoai(),
            entity.getEmail(),
            entity.getTrangThai(),
            entity.getChucVu(),
            entity.getMaQL(),
            entity.getMaNhanVien()
        };
        XJdbc.executeUpdate(update, values);

    }


    @Override
    public List<NhanVienEntity> findAll() {
        return XQuery.getBeanList(NhanVienEntity.class, findAll);
    }

    public NhanVienEntity GetMaMax() {
        return XQuery.getSingleBean(NhanVienEntity.class, getMaMax);
    }

    public List<NhanVienEntity> findByMaQL(String ma) {
        return XQuery.getBeanList(NhanVienEntity.class, findByMaQL, ma);
    }

    @Override
    public void deleteById(String id) {
                XJdbc.executeUpdate(deleteByMa, id);       
    }

    @Override
    public List<NhanVienEntity> findById(String ma) {
        return XQuery.getBeanList(NhanVienEntity.class, SearchByMa, ma, "%" + ma + "%", ma, "%" + ma + "%");
    }

}
