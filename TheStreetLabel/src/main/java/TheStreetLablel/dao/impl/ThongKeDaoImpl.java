/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TheStreetLablel.dao.impl;


import TheStreetLablel.util.XQuery;
import java.math.BigDecimal;
import TheStreetLablel.dao.ThongKeDao;
import TheStreetLablel.model.thongke.ThongKe1;
import TheStreetLablel.model.thongke.ThongKe2;
import TheStreetLablel.model.thongke.ThongKeDoanhThu7Ngay;
import TheStreetLablel.model.thongke.ThongKeDoanhThuNam;
import TheStreetLablel.model.thongke.ThongKeDoanhThuNgay;
import TheStreetLablel.model.thongke.ThongKeDoanhThuThang;
import java.util.Date;
import java.util.List;

/**
 *
 * @author DLC
 */
public class ThongKeDaoImpl implements ThongKeDao{
    String getDoanhThuNam = """
                            SELECT 
                            SUM(SoTienSauKhiGiam) AS DoanhThuNam
                            FROM HOADON
                            WHERE YEAR(NgayMua) = YEAR(GETDATE())
                            """;
    String getDoanhThuNgay = """
                             SELECT 
                             SUM(SoTienSauKhiGiam) AS DoanhThuNgay
                             FROM HOADON
                             WHERE CONVERT(DATE, NgayMua) = CONVERT(DATE, GETDATE())
                             """;
    String getDoanhThu7Ngay = """
                              SELECT
                              SUM(SoTienSauKhiGiam) AS DoanhThu7Ngay
                              FROM HOADON
                              WHERE NgayMua >= DATEADD(DAY, -7, GETDATE())
                              """;
    String getDoanhThuThang = """
                              SELECT 
                              SUM(SoTienSauKhiGiam) AS DoanhThuThang
                              FROM HOADON
                              WHERE MONTH(NgayMua) = MONTH(GETDATE())
                              """;
    String getAllDoanhThu = """
                            SELECT YEAR(NgayMua) AS Nam,
                                   (SELECT SUM(SoTienSauKhiGiam) FROM HOADON GROUP BY YEAR(NgayMua)) AS DoanhThuNam,
                                   (SELECT TOP 1 MONTH(NgayMua) FROM HOADON GROUP BY YEAR(NgayMua), MONTH(NgayMua) ORDER BY SUM(SoTienSauKhiGiam) DESC) AS ThangDoanhThuCaoNhat,
                                   (SELECT TOP 1 MONTH(NgayMua) FROM HOADON GROUP BY YEAR(NgayMua), MONTH(NgayMua) ORDER BY SUM(SoTienSauKhiGiam) ASC) AS ThangDoanhThuThapNhat,
                                   (SELECT AVG(SUM(SoTienSauKhiGiam)) OVER() FROM HOADON GROUP BY YEAR(NgayMua)) AS DoanhThuTB
                            FROM HOADON
                            GROUP BY YEAR(NgayMua)
                            ORDER BY Nam;
                            """;
    String getDoanhThuTungNgay = """
                                 SELECT NgayMua AS ThoiGian,
                                 SUM(SoTienSauKhiGiam) AS DoanhThu,
                                 COUNT(MaHoaDon) AS SoHoaDon
                                 FROM HOADON
                                 WHERE TrangThai = 1
                                 GROUP BY NgayMua
                                 ORDER BY NgayMua
                                 """;
    String SearchByNgay = """
                          SELECT NgayMua AS ThoiGian,
                          SUM(SoTienSauKhiGiam) AS DoanhThu,
                          COUNT(MaHoaDon) AS SoHoaDon
                          FROM HOADON
                          WHERE NgayMua = ?
                          GROUP BY NgayMua
                          """;

    @Override
    public ThongKeDoanhThuNam fillDoanhThuNam() {
        return XQuery.getSingleBean(ThongKeDoanhThuNam.class, getDoanhThuNam);
    }

    @Override
    public ThongKeDoanhThuNgay fillDoanhThuNgay() {
        return XQuery.getSingleBean(ThongKeDoanhThuNgay.class, getDoanhThuNgay);
    }

    @Override
    public ThongKeDoanhThu7Ngay fillDoanhThu7Ngay() {
        return XQuery.getSingleBean(ThongKeDoanhThu7Ngay.class, getDoanhThu7Ngay);
    }

    @Override
    public ThongKeDoanhThuThang fillDoanhThuthang() {
        return XQuery.getSingleBean(ThongKeDoanhThuThang.class, getDoanhThuThang);
    }

    @Override
    public ThongKe2 create(ThongKe2 entity) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void update(ThongKe2 entity) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }




    @Override
    public List<ThongKe1> getAllDoanhThu() {
        return XQuery.getBeanList(ThongKe1.class, getAllDoanhThu);
    }

    @Override
    public List<ThongKe2> getDoanhThuTungNgay() {
        return XQuery.getBeanList(ThongKe2.class, getDoanhThuTungNgay);
    }

    @Override
    public List<ThongKe2> SearchByNgay(Date ngaybatdau){
        return XQuery.getBeanList(ThongKe2.class, SearchByNgay, ngaybatdau);
    }

    @Override
    public void deleteById(String id) {
        
    }

    @Override
    public List<ThongKe2> findAll() {
        return XQuery.getBeanList(ThongKe2.class, getAllDoanhThu);
    }

    @Override
    public List<ThongKe2> findById(String id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
