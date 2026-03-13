/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TheStreetLablel.dao;

import TheStreetLablel.model.sanpham.ThuongHieu;
import TheStreetLablel.util.XJdbc;
import TheStreetLablel.util.XQuery;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Admin
 */
public class ThuongHieuDAO {
    String getAllSql = """
                       SELECT [MaThuongHieu]
                             ,[TenThuongHieu]
                         FROM [The_Street_Label].[dbo].[THUONGHIEU]
                    """;
    String createSql = """
                       INSERT INTO [dbo].[THUONGHIEU]
                                  ([MaThuongHieu]
                                  ,[TenThuongHieu])
                            VALUES
                                  (?,?)
                       """;

    String getMaMax = """
                      SELECT TOP 1 [MaThuongHieu]
                            ,[TenThuongHieu]
                        FROM [The_Street_Label].[dbo].[ThuongHieu]
                        ORDER BY [MaThuongHieu] DESC
                      """;
    String getByNameSql = """
                        SELECT [MaThuongHieu]
                            ,[TenThuongHieu]
                        FROM [The_Street_Label].[dbo].[ThuongHieu]
                        WHERE [TenThuongHieu] = ?
                    """;
    public List<ThuongHieu> getAll(){
        return XQuery.getBeanList(ThuongHieu.class, getAllSql);
    }
    
    public void create(ThuongHieu entity){
        Object[] values = {
            entity.getMaThuongHieu(),
            entity.getTenThuongHieu()
        };
        XJdbc.executeUpdate(createSql, values);
    }
    public List<ThuongHieu> getByName(String ten){
        return XQuery.getBeanList(ThuongHieu.class, getByNameSql, ten);
    }
    
    public ThuongHieu getMaMax(){
        return XQuery.getSingleBean(ThuongHieu.class, getMaMax);
    }

}
