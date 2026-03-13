/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package TheStreetLablel.dao;

import TheStreetLablel.model.giamgia.GiamGia;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;

/**
 *
 * @author DLC
 */
public interface GiamGiaDao extends CrudDAO<GiamGia, String>{
    List<GiamGia> findAll();
    List<GiamGia> SearchByMa(String ma);
    GiamGia getMaMax();
    GiamGia createSetMa(GiamGia entity);
    List<GiamGia> SearchByLoaiGiam(String loaiGiam);
    List<GiamGia> SearchByTrangThai(String trangThai);
    List<GiamGia> SearchByNgay(LocalDate ngayBatDau, LocalDate ngayHetHan);
    List<GiamGia> SearchByDieuKien(BigDecimal dieuKien);
}
