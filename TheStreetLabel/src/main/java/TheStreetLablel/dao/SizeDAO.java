/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TheStreetLablel.dao;

import TheStreetLablel.model.sanpham.Size;
import TheStreetLablel.util.XJdbc;
import TheStreetLablel.util.XQuery;
import java.util.List;

/**
 *
 * @author Admin
 */
public class SizeDAO {
            String getAllSql = """
SELECT [MaSize]
      ,[Size]
  FROM [The_Street_Label].[dbo].[SIZE]
                    """;
            String createSql = """
                               INSERT INTO [dbo].[SIZE]
                                          ([MaSize]
                                          ,[Size])
                                    VALUES
                                          (?,?)
                               """;
                              String getByNameSql = """
                      SELECT  [MaSize]
                                                   ,[Size]
                                            FROM [The_Street_Label].[dbo].[Size]
                                            WHERE [Size] = ?
                    """;
         String getMaMax = """
                    SELECT TOP 1 MaSize, Size
                                        FROM [The_Street_Label].[dbo].[Size]
                                        ORDER BY MaSize DESC
                           """;
    public List<Size> getAll(){
        return XQuery.getBeanList(Size.class, getAllSql);
    }
    public void create(Size entity){
        Object[] values = {
           entity.getMaSize(),
            entity.getSize()
        };
        XJdbc.executeUpdate(createSql, values);
    }
    
       public List<Size> getByName(String ten){
        return XQuery.getBeanList(Size.class, getByNameSql, ten);
    }
                
        public Size getMaMax(){
           return XQuery.getSingleBean(Size.class, getMaMax);
        }
}
