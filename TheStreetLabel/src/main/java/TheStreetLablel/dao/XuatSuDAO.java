/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TheStreetLablel.dao;

import TheStreetLablel.model.sanpham.XuatSu;
import TheStreetLablel.util.XJdbc;
import TheStreetLablel.util.XQuery;
import java.util.List;

/**
 *
 * @author Admin
 */
public class XuatSuDAO {
                String getAllSql = """
SELECT  [MaXuatXu]
      ,[XuatXu]
  FROM [The_Street_Label].[dbo].[XUATXU]
                    """;
                String createSql = """
                                   INSERT INTO [dbo].[XUATXU]
                                              ([MaXuatXu]
                                              ,[XuatXu])
                                        VALUES
                                              (?,?)
                                   """;
                
                  String getByNameSql = """
                      SELECT  [MaXuatXu]
                                                   ,[XuatXu]
                                            FROM [The_Street_Label].[dbo].[XuatXu]
                                            WHERE [XuatXu] = ?
                    """;
         String getMaMax = """
                    SELECT TOP 1 MaXuatXu, XuatXu
                                        FROM [The_Street_Label].[dbo].[XuatXu]
                                        ORDER BY MaXuatXu DESC
                           """;
    public List<XuatSu> getAll(){
        return XQuery.getBeanList(XuatSu.class, getAllSql);
    }
    public void create(XuatSu entity){
        Object[] values = {
            entity.getMaXuatXu(),
            entity.getXuatXu()
        };
        XJdbc.executeUpdate(createSql , values);
    }
    
        public List<XuatSu> getByName(String ten){
        return XQuery.getBeanList(XuatSu.class, getByNameSql, ten);
    }
                
        public XuatSu getMaMax(){
           return XQuery.getSingleBean(XuatSu.class, getMaMax);
        }
}
