/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TheStreetLablel.dao.impl;


import TheStreetLablel.model.taikhoan.TaiKhoan;
import TheStreetLablel.util.XJdbc;
import TheStreetLablel.util.XQuery;
import java.util.List;


/**
 *
 * @author Huu
 */
public class TaiKhoanDAOImpl implements TaiKhoanDAO {
    String getAllSQL = """
                       SELECT TK.MaTaiKhoan, TK.Username, TK.Password, TK.TrangThai, NV.MaNhanVien
                       FROM TAIKHOAN TK
                       LEFT JOIN NHANVIEN NV ON TK.MaNhanVien = NV.MaNhanVien
                       """;
    public List<TaiKhoan> getAll(){
        return XQuery.getBeanList(TaiKhoan.class, getAllSQL);
    }

    String createSQL = """
                       INSERT INTO TAIKHOAN (MaTaiKhoan, Username, Password, TrangThai, MaNhanVien)
                       VALUES (?, ?, ?, ?, ?)
                       
                       """; 
    String updateSQL = """
                       UPDATE TAIKHOAN  
                       SET Username = ?, Password = ?, TrangThai = ?, MaNhanVien = ?
                       WHERE MaTaiKhoan = ?
                       
                       """;
    String deleteByID = """
                        DELETE FROM TAIKHOAN
                        WHERE MaTaiKhoan = ?
                        """;
    String findByID = """
                        SELECT TK.MaTaiKhoan, TK.Username, TK.Password, TK.TrangThai, NV.MaNhanVien
                        FROM TAIKHOAN TK
                        LEFT JOIN NHANVIEN NV ON TK.MaNhanVien = NV.MaNhanVien
                        WHERE MaTaiKhoan = ?
                      """;
    
    String getmaMax = """
                      SELECT TOP 1  [MaTaiKhoan]
                      FROM [TAIKHOAN]
                      ORDER BY MaTaiKhoan DESC
                      """;

    
    public TaiKhoan getmaMax(){
        return XQuery.getSingleBean(TaiKhoan.class, getmaMax);
    }
    @Override
    public TaiKhoan create(TaiKhoan entity) {
        Object [] values = {
            entity.getMaTaiKhoan(),
            entity.getUsername(),
            entity.getPassword(),
            entity.getTrangThai(),
            entity.getMaNhanVien()
            
        };
        XJdbc.executeUpdate(createSQL, values);
        return entity;
    }
    @Override
    public void update(TaiKhoan entity) {
        Object [] values = {
            entity.getUsername(),
            entity.getPassword(),
            entity.getTrangThai(),
            entity.getMaNhanVien(),
            entity.getMaTaiKhoan()

        };
        XJdbc.executeUpdate(updateSQL, values);
    }

    @Override
    public void deleteById(String id) {
        XJdbc.executeUpdate(deleteByID, id);
    
    }



    @Override
    public List<TaiKhoan> findAll() {
        return XQuery.getBeanList(TaiKhoan.class, getAllSQL);
    }

    @Override
    public List<TaiKhoan> findById(String id) {
        return  XQuery.getBeanList(TaiKhoan.class,findByID, id);
    }
    
    @Override
        public TaiKhoan findById2(String id) {
        return  XQuery.getSingleBean(TaiKhoan.class,findByID, id);
    }

    
}
