/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TheStreetLablel.dao;

import TheStreetLablel.model.sanpham.KieuDang;
import TheStreetLablel.util.XJdbc;
import TheStreetLablel.util.XQuery;
import java.util.List;

/**
 *
 * @author Admin
 */
public class KieuDangDAO {
        String getAllSql = """
SELECT  [MaKieuDang]
                             ,[KieuDang]
                         FROM [The_Street_Label].[dbo].[KIEUDANG]
                    """;
        String createSql ="""
                          INSERT INTO [dbo].[KIEUDANG]
                                     ([MaKieuDang]
                                     ,[KieuDang])
                               VALUES
                                     (?,?)
                          """;

                  String getByNameSql = """
                      SELECT  [MaKieuDang]
                             ,[KieuDang]
                      FROM [The_Street_Label].[dbo].[KIEUDANG]
                      WHERE [KieuDang] = ?
                    """;
         String getMaMax = """
                    SELECT TOP 1 MaKieuDang, KieuDang
                    FROM [The_Street_Label].[dbo].[KIEUDANG]
                    ORDER BY MaKieuDang DESC
                           """;
    public List<KieuDang> getAll(){
        return XQuery.getBeanList(KieuDang.class, getAllSql);
    }
    
    public void create(KieuDang entity){
        Object[] values = {
          entity.getMaKieuDang(),
            entity.getKieuDang()
        };
        XJdbc.executeUpdate(createSql, values);
    }

    public List<KieuDang> getByName(String ten){
        return XQuery.getBeanList(KieuDang.class, getByNameSql, ten);
    }
                
        public KieuDang getMaMax(){
           return XQuery.getSingleBean(KieuDang.class, getMaMax);
        }
}
