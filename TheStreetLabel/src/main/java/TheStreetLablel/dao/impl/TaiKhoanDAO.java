/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package TheStreetLablel.dao.impl;


import TheStreetLablel.dao.CrudDAO;
import TheStreetLablel.model.taikhoan.TaiKhoan;

import java.util.List;

/**
 *
 * @author Huu
 */
public interface TaiKhoanDAO extends CrudDAO<TaiKhoan, String> {
    List<TaiKhoan> findAll();
    TaiKhoan getmaMax();
    TaiKhoan findById2(String id);
}
