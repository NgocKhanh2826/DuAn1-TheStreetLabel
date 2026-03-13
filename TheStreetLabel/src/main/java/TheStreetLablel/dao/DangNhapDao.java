/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TheStreetLablel.dao;

import TheStreetLablel.model.DanhNhap.DangNhap;
import TheStreetLablel.util.XQuery;

/**
 *
 * @author Admin
 */
public class DangNhapDao {
    String checkTk = """
                     SELECT tk.UserName,
                            tk.Password,
                            nv.MaNhanVien,
                            nv.HoTenNhanVien,
                            nv.ChucVu,
                     	   tk.TrangThai
                     FROM TAIKHOAN tk
                     JOIN NHANVIEN nv ON nv.MaNhanVien = tk.MaNhanVien
                     WHERE tk.UserName COLLATE SQL_Latin1_General_CP1_CS_AS = ?;
                     """;
    
    public DangNhap checkTk(String Username){
       return XQuery.getSingleBean(DangNhap.class,checkTk , Username);
    }
}
