/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TheStreetLablel.model.thongke;

import java.math.BigDecimal;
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
public class ThongKe1 {
    private Integer Nam;
    private BigDecimal DoanhThuNam;
    private Integer ThangDoanhThuCaoNhat;
    private Integer ThangDoanhThuThapNhat;
    private BigDecimal DoanhThuTB;
}
