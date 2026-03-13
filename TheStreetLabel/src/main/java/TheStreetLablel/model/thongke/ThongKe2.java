/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TheStreetLablel.model.thongke;

import java.math.BigDecimal;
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
public class ThongKe2 {
    private Date ThoiGian;
    private BigDecimal DoanhThu;
    private Integer SoHoaDon;
   
}
