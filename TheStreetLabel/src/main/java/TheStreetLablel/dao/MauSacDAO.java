/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TheStreetLablel.dao;

import TheStreetLablel.model.sanpham.MauSac;
import TheStreetLablel.util.XJdbc;
import TheStreetLablel.util.XQuery;
import java.util.List;

/**
 *
 * @author Admin
 */
public class MauSacDAO {
        String getAllSql = """
SELECT [MaMauSac]
                             ,[MauSac]
                         FROM [The_Street_Label].[dbo].[MAUSAC]
                    """;
        String createSql = """
                           INSERT INTO [dbo].[MAUSAC]
                                      ([MaMauSac]
                                      ,[MauSac])
                                VALUES
                                      (?,?)
                           """;
                          String getByNameSql = """
                      SELECT  [MaMauSac]
                                                   ,[MauSac]
                                            FROM [The_Street_Label].[dbo].[MauSac]
                                            WHERE [MauSac] = ?
                    """;
         String getMaMax = """
                    SELECT TOP 1 MaMauSac, MauSac
                                        FROM [The_Street_Label].[dbo].[MauSac]
                                        ORDER BY MaMauSac DESC
                           """;
    public List<MauSac> getAll(){
        return XQuery.getBeanList(MauSac.class, getAllSql);
    }
    public void create(MauSac entity){
        Object[] values = {
          entity.getMaMauSac(),
            entity.getMauSac()
        };
        XJdbc.executeUpdate(createSql, values);
    }
        public List<MauSac> getByName(String ten){
        return XQuery.getBeanList(MauSac.class, getByNameSql, ten);
    }
                
        public MauSac getMaMax(){
           return XQuery.getSingleBean(MauSac.class, getMaMax);
        }
}
