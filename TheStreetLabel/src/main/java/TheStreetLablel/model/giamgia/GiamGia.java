/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TheStreetLablel.model.giamgia;

import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Date;

/**
 *
 * @author DLC
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GiamGia {
    private String MaGiamGia;
    private LocalDate NgayBatDau;
    private LocalDate NgayHetHan;
    private String LoaiGiam;
    private BigDecimal MucGiamToiDa;
    private BigDecimal Giatri;
    private BigDecimal DieuKien;
    private Boolean TrangThai;
    
    
//        MaGiamGia NVARCHAR(20) PRIMARY KEY,
//    NgayBatDau DATE NOT NULL,
//    NgayHetHan DATE NOT NULL,
//    LoaiGiam NVARCHAR(10) NOT NULL,
//    MucGiamToiDa DECIMAL(18, 2), 
//    GiaTri DECIMAL(18, 2) NOT NULL,
//    DieuKien DECIMAL(18, 2) NOT NULL,
//    TrangThai BIT NOT NULL
}
