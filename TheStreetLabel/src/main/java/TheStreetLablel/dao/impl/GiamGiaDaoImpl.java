/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TheStreetLablel.dao.impl;

import TheStreetLablel.dao.GiamGiaDao;
import TheStreetLablel.model.giamgia.GiamGia;

import TheStreetLablel.util.XJdbc;
import TheStreetLablel.util.XQuery;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;

/**
 *
 * @author DLC
 */
public class GiamGiaDaoImpl implements GiamGiaDao{
    
    String findAll = """
                     SELECT *
                     FROM GIAMGIA
                     """;
    String create = """
                    INSERT INTO GIAMGIA(
                    MaGiamGia,
                    NgayBatDau,
                    NgayHetHan,
                    LoaiGiam,
                    MucGiamToiDa,
                    Giatri,
                    DieuKien,
                    TrangThai
                    )
                    VALUES(?,?,?,?,?,?,?,?)
                    """;
    String update = """
                    UPDATE GIAMGIA
                    SET 
                    NgayBatDau = ?,
                    NgayHetHan = ?,
                    LoaiGiam = ?,
                    MucGiamToiDa = ?,
                    Giatri = ?,
                    DieuKien = ?,
                    TrangThai = ?
                    WHERE MaGiamGia = ?
                    """;
    String deleteByMa = """
                        DELETE FROM GIAMGIA
                        WHERE MaGiamGia = ?
                        """;
    String findById = """
                        SELECT [MaGiamGia]
                            ,[NgayBatDau]
                            ,[NgayHetHan]
                            ,[LoaiGiam]
                            ,[MucGiamToiDa]
                            ,[GiaTri]
                            ,[DieuKien]
                            ,[TrangThai]
                        FROM [The_Street_Label].[dbo].[GiamGia]
                        WHERE MaGiamGia = ?
                      """;
    String SearchByMa = """
                        SELECT *
                        FROM GIAMGIA
                        WHERE MaGiamGia = ?
                        """;
    String SortByMa = """
                      SELECT *
                      FROM GIAMGIA
                      ORDER BY MaGiamGia
                      """;
    
    String getmaMax = """
                   SELECT TOP 1 [MaGiamGia]
                         ,[NgayBatDau]
                         ,[NgayHetHan]
                         ,[LoaiGiam]
                         ,[MucGiamToiDa]
                         ,[GiaTri]
                         ,[DieuKien]
                         ,[TrangThai]
                     FROM [The_Street_Label].[dbo].[GiamGia]
                     ORDER BY MaGiamGia DESC
                   """;
    String LocByloaiGiam = """
                         SELECT *
                         FROM GIAMGIA
                         WHERE LoaiGiam = ?
                         """;
    String LocByTrangThai = """
                            SELECT 
                            *
                            FROM GIAMGIA
                            WHERE TrangThai = ?
                            """;
    String LocByNgay = """
                       SELECT *
                       FROM GIAMGIA
                       WHERE NgayBatDau <= ? AND NgayHetHan >= ?
                       """;
    
    String SearchByDieuKien = """
                        SELECT *
                        FROM GIAMGIA
                        WHERE DieuKien = ?
                        """;
    @Override
    public List<GiamGia> findAll() {
        return XQuery.getBeanList(GiamGia.class, findAll);
    }

    @Override
    public GiamGia create(GiamGia entity) {
        Object[] values = {
            entity.getMaGiamGia(),
            entity.getNgayBatDau(),
            entity.getNgayHetHan(),
            entity.getLoaiGiam(),
            entity.getMucGiamToiDa(),
            entity.getGiatri(),
            entity.getDieuKien(),
            entity.getTrangThai(),
            
        };
        XJdbc.executeUpdate(create, values);
        return entity;
    }

    @Override
    public void update(GiamGia entity) {
        Object[] values = {
            entity.getNgayBatDau(),
            entity.getNgayHetHan(),
            entity.getLoaiGiam(),
            entity.getMucGiamToiDa(),
            entity.getGiatri(),
            entity.getDieuKien(),
            entity.getTrangThai(),
            entity.getMaGiamGia()
        };
        XJdbc.executeUpdate(update, values);
    }





    @Override
    public void deleteById(String id) {
        XJdbc.executeUpdate(deleteByMa, id);
    }

    @Override
    public List<GiamGia> findById(String id) {
        return XQuery.getBeanList(GiamGia.class, findById, id);
    }
    
    public GiamGia findByMa(String ma){
        return XQuery.getSingleBean(GiamGia.class, findById, ma);
    }


    @Override
    public List<GiamGia> SearchByMa(String ma) {
        return XQuery.getBeanList(GiamGia.class, SearchByMa, ma);
    }

    @Override
    public GiamGia getMaMax() {
        return XQuery.getSingleBean(GiamGia.class, getmaMax);
    }

    @Override
    public GiamGia createSetMa(GiamGia entity) {
        Object[] values = {
            entity.getNgayBatDau(),
            entity.getNgayHetHan(),
            entity.getLoaiGiam(),
            entity.getMucGiamToiDa(),
            entity.getGiatri(),
            entity.getDieuKien(),
            entity.getTrangThai(),
            
        };
        XJdbc.executeUpdate(getmaMax, values);
        return entity;
    }

    

    @Override
    public List<GiamGia> SearchByTrangThai(String trangThai) {
        return XQuery.getBeanList(GiamGia.class, LocByTrangThai, trangThai);
    }

    @Override
    public List<GiamGia> SearchByNgay(LocalDate ngayBatDau, LocalDate ngayHetHan) {
        Object[] values = {
                      ngayBatDau, 
                      ngayHetHan
                  };
        return XQuery.getBeanList(GiamGia.class, LocByNgay, values);
    }

    @Override
    public List<GiamGia> SearchByLoaiGiam(String loaiGiam) {
        return XQuery.getBeanList(GiamGia.class, LocByloaiGiam, loaiGiam);
    }

    @Override
    public List<GiamGia> SearchByDieuKien(BigDecimal dieuKien) {
        return XQuery.getBeanList(GiamGia.class, SearchByDieuKien, dieuKien);
    }

}
