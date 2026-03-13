
package TheStreetLablel.model.hoadon;



import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 *
 * @author Admin
 */
@AllArgsConstructor
@NoArgsConstructor
@Data

public class HoaDonChiTiet {
    	private String MaHoaDonCT ;
        private BigDecimal DonGia;
	private Integer tongSoLuongSP;
	private String MaHoaDon;
	private String MaSanPhamCT;
//    MaHoaDonCT NVARCHAR(15) PRIMARY KEY,
//    DonGia DECIMAL(18,2) NOT NULL,
//    TongSoLuongSP INT NOT NULL,
//    MaHoaDon NVARCHAR(15) NOT NULL,
//    MaSanPhamCT NVARCHAR(15) NOT NULL,
        
}
