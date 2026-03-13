/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package TheStreetLablel.dao;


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
public interface ThongKeDao extends CrudDAO<ThongKe2, String>{
    ThongKeDoanhThuNam fillDoanhThuNam();
    ThongKeDoanhThuNgay fillDoanhThuNgay();
    ThongKeDoanhThu7Ngay fillDoanhThu7Ngay();
    ThongKeDoanhThuThang fillDoanhThuthang();
    List<ThongKe1> getAllDoanhThu();
    List<ThongKe2> getDoanhThuTungNgay();
    List<ThongKe2> SearchByNgay(Date ngaybatdau);
}
