/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TheStreetLablel.model.nhanvien;


import java.util.Date;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


/**
 *
 * @author DLC
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class NhanVienEntity {
    private String MaNhanVien;
    private String HoTenNhanVien;
    private Boolean GioiTinh;
    private Date NgaySinh;
    private String SoDienThoai;
    private String Email;
    private Boolean TrangThai;
    private String ChucVu;
    private String MaQL;
}
