/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TheStreetLablel.dao;

import TheStreetLablel.model.response.SanPhamResponse;
import TheStreetLablel.util.XQuery;
import java.math.BigDecimal;
import java.util.List;

/**
 *
 * @author Admin
 */
public class SanPhamResponseDAO {
    String getAllSql = """
                      SELECT SP.MaSanPham
                                                  ,SP.TenSanPham
                                                  ,SP.GiaBan AS GiaBan
                                                  ,SP.MoTa
                                                  ,TH.TenThuongHieu
                                                  ,KD.KieuDang
                                                  ,DG.LoaiDeGiay AS LoaiDeGiay
                                                  ,XX.XuatXu
                                              FROM [The_Street_Label].[dbo].[SANPHAM] SP
                                              LEFT JOIN THUONGHIEU TH ON TH.MaThuongHieu = SP.MaThuongHieu
                                              LEFT JOIN KIEUDANG KD ON KD.MaKieuDang = SP.MaKieuDang
                                              LEFT JOIN XUATXU XX ON XX.MaXuatXu = SP.MaXuatXu
                                              LEFT JOIN DeGiay DG ON DG.MaDeGiay = SP.MaDeGiay
                       
                       """;
    String findById = """
                                            SELECT SP.MaSanPham
                                                                                              ,SP.TenSanPham
                                                                                              ,SP.GiaBan AS GiaBan
                                                                                              ,SP.MoTa
                                                                                              ,TH.TenThuongHieu
                                                                                              ,KD.KieuDang
                                                                                              ,DG.LoaiDeGiay AS LoaiDeGiay
                                                                                              ,XX.XuatXu
                                                                                          FROM [The_Street_Label].[dbo].[SANPHAM] SP
                                                                                          LEFT JOIN THUONGHIEU TH ON TH.MaThuongHieu = SP.MaThuongHieu
                                                                                          LEFT JOIN KIEUDANG KD ON KD.MaKieuDang = SP.MaKieuDang
                                                                                          LEFT JOIN XUATXU XX ON XX.MaXuatXu = SP.MaXuatXu
                                                                                          LEFT JOIN DEGIAY DG ON DG.MaDeGiay = SP.MaDeGiay
                                              WHERE SP.MaSanPham = ?
                      """;
        String locByXuatXu = """
                                            SELECT SP.MaSanPham
                                                  ,SP.TenSanPham
                                                  ,SP.GiaBan AS GiaBan
                                                  ,SP.MoTa
                                                  ,TH.TenThuongHieu
                                                  ,KD.KieuDang
                                                  ,DG.LoaiDeGiay AS LoaiDeGiay
                                                  ,XX.XuatXu
                                              FROM [The_Street_Label].[dbo].[SANPHAM] SP
                                              LEFT JOIN THUONGHIEU TH ON TH.MaThuongHieu = SP.MaThuongHieu
                                              LEFT JOIN KIEUDANG KD ON KD.MaKieuDang = SP.MaKieuDang
                                              LEFT JOIN XUATXU XX ON XX.MaXuatXu = SP.MaXuatXu
                                              LEFT JOIN DEGIAY DG ON DG.MaDeGiay = SP.MaDeGiay
                                              WHERE XX.XuatXu = ?
                         """;
        String locByMauSacSP= """
                                            SELECT SP.MaSanPham
                                                                                              ,SP.TenSanPham
                                                                                              ,SP.GiaBan AS GiaBan
                                                                                              ,SP.MoTa
                                                                                              ,TH.TenThuongHieu
                                                                                              ,KD.KieuDang
                                                                                              ,DG.LoaiDeGiay AS LoaiDeGiay
                                                                                              ,XX.XuatXu
                                                                                          FROM [The_Street_Label].[dbo].[SanPhamChiTiet] SPCT
                                            						  LEFT JOIN SanPham SP ON SPCT.MaSanPham = SP.MaSanPham
                                                                                          LEFT JOIN THUONGHIEU TH ON TH.MaThuongHieu = SP.MaThuongHieu
                                                                                          LEFT JOIN KIEUDANG KD ON KD.MaKieuDang = SP.MaKieuDang
                                                                                          LEFT JOIN XUATXU XX ON XX.MaXuatXu = SP.MaXuatXu
                                                                                          LEFT JOIN DEGIAY DG ON DG.MaDeGiay = SP.MaDeGiay
                                            						  JOIN MauSac MS ON SPCT.MaMauSac = MS.MaMauSac
                                                                                          WHERE MS.MauSac = ?
                                                                      
                         """;   
        String locBySizeSp = """
                                                                         SELECT SP.MaSanPham
                                                                               ,SP.TenSanPham
                                                                               ,SP.GiaBan AS GiaBan
                                                                               ,SP.MoTa
                                                                               ,TH.TenThuongHieu
                                                                               ,KD.KieuDang
                                                                               ,DG.LoaiDeGiay AS LoaiDeGiay
                                                                               ,XX.XuatXu
                                                                           FROM [The_Street_Label].[dbo].[SanPhamChiTiet] SPCT
                             											  LEFT JOIN SanPham SP ON SPCT.MaSanPham = SP.MaSanPham
                                                                           LEFT JOIN THUONGHIEU TH ON TH.MaThuongHieu = SP.MaThuongHieu
                                                                           LEFT JOIN KIEUDANG KD ON KD.MaKieuDang = SP.MaKieuDang
                                                                           LEFT JOIN XUATXU XX ON XX.MaXuatXu = SP.MaXuatXu
                                                                           LEFT JOIN DEGIAY DG ON DG.MaDeGiay = SP.MaDeGiay
                             											  JOIN Size S ON SPCT.MaSize = S.MaSize
                                                                           WHERE S.Size = ?
                             """;
        String locByThuongHieuSp = """
                                                                               SELECT SP.MaSanPham
                                                                                     ,SP.TenSanPham
                                                                                     ,SP.GiaBan AS GiaBan
                                                                                     ,SP.MoTa
                                                                                     ,TH.TenThuongHieu
                                                                                     ,KD.KieuDang
                                                                                     ,DG.LoaiDeGiay AS LoaiDeGiay
                                                                                     ,XX.XuatXu
                                                                                 FROM [The_Street_Label].[dbo].[SanPhamChiTiet] SPCT
                                   											  LEFT JOIN SanPham SP ON SPCT.MaSanPham = SP.MaSanPham
                                                                                 LEFT JOIN THUONGHIEU TH ON TH.MaThuongHieu = SP.MaThuongHieu
                                                                                 LEFT JOIN KIEUDANG KD ON KD.MaKieuDang = SP.MaKieuDang
                                                                                 LEFT JOIN XUATXU XX ON XX.MaXuatXu = SP.MaXuatXu
                                                                                 LEFT JOIN DEGIAY DG ON DG.MaDeGiay = SP.MaDeGiay
                                                                                 WHERE TH.TenThuongHieu = ?
                                   """;
        String locByKhoangGiaSp = """
                                                                              SELECT SP.MaSanPham
                                                                                    ,SP.TenSanPham
                                                                                    ,SP.GiaBan AS GiaBan
                                                                                    ,SP.MoTa
                                                                                    ,TH.TenThuongHieu
                                                                                    ,KD.KieuDang
                                                                                    ,DG.LoaiDeGiay AS LoaiDeGiay
                                                                                    ,XX.XuatXu
                                                                                FROM [The_Street_Label].[dbo].[SanPhamChiTiet] SPCT
                                  											  LEFT JOIN SanPham SP ON SPCT.MaSanPham = SP.MaSanPham
                                                                                LEFT JOIN THUONGHIEU TH ON TH.MaThuongHieu = SP.MaThuongHieu
                                                                                LEFT JOIN KIEUDANG KD ON KD.MaKieuDang = SP.MaKieuDang
                                                                                LEFT JOIN XUATXU XX ON XX.MaXuatXu = SP.MaXuatXu
                                                                                LEFT JOIN DEGIAY DG ON DG.MaDeGiay = SP.MaDeGiay
                                                                                WHERE GiaBan BETWEEN ? AND ?
                                  """;
        String findByName = """
 SELECT SP.MaSanPham
                                                                                                                          ,SP.TenSanPham
                                                                                                                          ,SP.GiaBan AS GiaBan
                                                                                                                          ,SP.MoTa
                                                                                                                          ,TH.TenThuongHieu
                                                                                                                          ,KD.KieuDang
                                                                                                                          ,DG.LoaiDeGiay AS LoaiDeGiay
                                                                                                                          ,XX.XuatXu
                                                                                                                      FROM [The_Street_Label].[dbo].[SANPHAM] SP
                                                                                                                      LEFT JOIN THUONGHIEU TH ON TH.MaThuongHieu = SP.MaThuongHieu
                                                                                                                      LEFT JOIN KIEUDANG KD ON KD.MaKieuDang = SP.MaKieuDang
                                                                                                                      LEFT JOIN XUATXU XX ON XX.MaXuatXu = SP.MaXuatXu
                                                                                                                      LEFT JOIN DEGIAY DG ON DG.MaDeGiay = SP.MaDeGiay
                                                                          WHERE SP.TenSanPham LIKE ?                            
                           """;
        String getMaMaxSP = """
                             SELECT TOP 1 SP.MaSanPham
                                                                                                                          ,SP.TenSanPham
                                                                                                                          ,SP.GiaBan AS GiaBan
                                                                                                                          ,SP.MoTa
                                                                                                                          ,TH.TenThuongHieu
                                                                                                                          ,KD.KieuDang
                                                                                                                          ,DG.LoaiDeGiay AS LoaiDeGiay
                                                                                                                          ,XX.XuatXu
                                                                                                                      FROM [The_Street_Label].[dbo].[SANPHAM] SP
                                                                                                                      LEFT JOIN THUONGHIEU TH ON TH.MaThuongHieu = SP.MaThuongHieu
                                                                                                                      LEFT JOIN KIEUDANG KD ON KD.MaKieuDang = SP.MaKieuDang
                                                                                                                      LEFT JOIN XUATXU XX ON XX.MaXuatXu = SP.MaXuatXu
                                                                                                                      LEFT JOIN DEGIAY DG ON DG.MaDeGiay = SP.MaDeGiay
                                                                  ORDER BY SP.MaSanPham DESC
                            """;

    public List<SanPhamResponse> getAll(){
        return XQuery.getBeanList(SanPhamResponse.class, getAllSql);
    }
    
    public List<SanPhamResponse> findById(String ma){
        return XQuery.getBeanList(SanPhamResponse.class, findById, ma);
    }
    
    public List<SanPhamResponse> findByXuatXu(String xuatXu){
        return XQuery.getBeanList(SanPhamResponse.class, locByXuatXu, xuatXu);
    }
        public List<SanPhamResponse> findByMauSacSP(String mauSac){
        return XQuery.getBeanList(SanPhamResponse.class, locByMauSacSP, mauSac);
    }
                public List<SanPhamResponse> findBySizeSP(String size){
        return XQuery.getBeanList(SanPhamResponse.class, locBySizeSp, size);
    }
       public List<SanPhamResponse> findByThuongHieuSP(String thuongHieu){
        return XQuery.getBeanList(SanPhamResponse.class, locByThuongHieuSp, thuongHieu);
    }
              public List<SanPhamResponse> findByThuongHieuSP(BigDecimal soTienMin, BigDecimal soTienMax){
                  Object[] values = {
                      soTienMin,
                      soTienMax
                  };
        return XQuery.getBeanList(SanPhamResponse.class, locByKhoangGiaSp, values);
    }
                  public List<SanPhamResponse> findByName(String tenSp){
        return XQuery.getBeanList(SanPhamResponse.class, findByName, "%"+tenSp+"%");
    }
    public SanPhamResponse getMaMaxSP(){
        return XQuery.getSingleBean(SanPhamResponse.class, getMaMaxSP);
    }
}
