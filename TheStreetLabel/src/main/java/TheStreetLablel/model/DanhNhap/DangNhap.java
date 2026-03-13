/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TheStreetLablel.model.DanhNhap;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 *
 * @author Admin
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class DangNhap {
     private String UserName;
     private String Password;
     private String MaNhanVien;
     private String HoTenNhanVien;
     private String ChucVu;
     private boolean TrangThai;
//SELECT tk.UserName,
//       tk.Password,
//       nv.MaNhanVien,
//       nv.HoTenNhanVien,
//       nv.ChucVu
//FROM TAIKHOAN tk
//JOIN NHANVIEN nv ON nv.MaNhanVien = tk.MaNhanVien
}
