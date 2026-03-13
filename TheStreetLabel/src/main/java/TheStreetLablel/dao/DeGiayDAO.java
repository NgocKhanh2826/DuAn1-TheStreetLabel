/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TheStreetLablel.dao;

import TheStreetLablel.model.sanpham.DeGiay;
import TheStreetLablel.util.XJdbc;
import TheStreetLablel.util.XQuery;
import java.util.List;

/**
 *
 * @author Admin
 */
public class DeGiayDAO {
            String getAllSql = """
SELECT [MaDeGiay]
      ,[LoaiDeGiay]
  FROM [The_Street_Label].[dbo].[DeGiay]
                    """;
            String createSql = """
                               INSERT INTO [dbo].[DEGIAY]
                                          ([MaDeGiay]
                                          ,[LoaiDeGiay])
                                    VALUES
                                          (?,?)
                               """;
          String getByNameSql = """
SELECT  [MaDeGiay]
                            ,[LoaiDeGiay]
                        FROM [The_Street_Label].[dbo].[DeGiay]
                        WHERE LoaiDeGiay = ?
                    """;
         String getMaMax = """
                    SELECT TOP 1 MaDeGiay, LoaiDeGiay
                                        FROM [The_Street_Label].[dbo].[DeGiay]
                                        ORDER BY MaDeGiay DESC
                           """;   
            
    public List<DeGiay> getAll(){
        return XQuery.getBeanList(DeGiay.class, getAllSql);
    }
    public void create(DeGiay entity){
        Object[] values = {
             entity.getMaDeGiay(),
            entity.getLoaiDeGiay()
        };
        XJdbc.executeUpdate(createSql, values);
    }
    
        public List<DeGiay> getByName(String ten){
        return XQuery.getBeanList(DeGiay.class, getByNameSql, ten);
    }
                
        public DeGiay getMaMax(){
           return XQuery.getSingleBean(DeGiay.class, getMaMax);
        }
}
