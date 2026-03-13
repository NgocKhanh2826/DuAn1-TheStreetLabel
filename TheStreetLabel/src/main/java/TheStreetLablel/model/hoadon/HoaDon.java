/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TheStreetLablel.model.hoadon;


import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 *
 * @author Admin
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
public class HoaDon {
	private String MaHoaDon;
        private LocalDate NgayMua;
        private BigDecimal SoTienTamTinh;
        private BigDecimal SoTienDuocGiam;
        private BigDecimal SoTienSauKhiGiam;
	private Integer TrangThai;
	private String MaGiamGia;
	private String MaNhanVien;
	private String MaKhachHang;


//    MaHoaDon NVARCHAR(15) PRIMARY KEY,
//    NgayMua DATE NOT NULL,
//    SoTienTamTinh DECIMAL(18,2) NOT NULL,
//    SoTienDuocGiam DECIMAL(18,2) NOT NULL,
//    SoTienSauKhiGiam DECIMAL(18,2) NOT NULL,
//    TrangThai INT NOT NULL, 
//    DaXoa BIT NOT NULL,
//    MaGiamGia NVARCHAR(20),
//    MaNhanVien NVARCHAR(10) NOT NULL,
//    MaKhachHang NVARCHAR(10) NOT NULL,
}
