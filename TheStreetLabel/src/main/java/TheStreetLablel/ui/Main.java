/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package TheStreetLablel.ui;

import TheStreetLablel.event.EventMenuSelected;
import TheStreetLablel.model.DanhNhap.DangNhap;
import TheStreetLablel.ui.sp.KhachHangUi;

import TheStreetLablel.util.XDialog;
import java.awt.Color;

import javax.swing.JComponent;
import javax.swing.JOptionPane;

public class Main extends javax.swing.JFrame {

    private Home home;
    private SanPhamUi sanPham;
    private DonHang donHang;
    private KhachHangUi khachHang;
    private NhanVien nhanVien;
    private TaiKhoanUi taiKhoan;
    private ThongKeUi thongKe;
    private GiamGiaUi giamGia;
    private BanHang banHang;
    private DangNhap tkDangNhap;

    public Main() {
        initComponents();
        home = new Home(this.tkDangNhap);
        sanPham = new SanPhamUi();
        donHang = new DonHang();
        khachHang = new KhachHangUi();
        nhanVien = new NhanVien();
        taiKhoan = new TaiKhoanUi();
        thongKe = new ThongKeUi();
        giamGia = new GiamGiaUi();
        banHang = new BanHang(this.tkDangNhap);
        init();
        setForm(new Home(this.tkDangNhap));
    }
    DangNhap taiKhoanLogin;

    public Main(DangNhap tkDangnhap) {
        this.tkDangNhap = tkDangnhap;
        taiKhoanLogin = this.tkDangNhap;
        initComponents();
        home = new Home(this.tkDangNhap);
        sanPham = new SanPhamUi();
        donHang = new DonHang();
        khachHang = new KhachHangUi();
        nhanVien = new NhanVien();
        taiKhoan = new TaiKhoanUi();
        thongKe = new ThongKeUi();
        giamGia = new GiamGiaUi();
        banHang = new BanHang(this.tkDangNhap);
        init();
        setForm(new Home(this.tkDangNhap));
        System.out.println(taiKhoanLogin.toString());
    }

    private void init() {
        setLocationRelativeTo(null);
        setBackground(new Color(0, 0, 0, 0));
        menu2.addEventSelected(new EventMenuSelected() {
            @Override
            public void selected(int index) {
                if (index == 0) {
                    setForm(home);
                } else if (index == 1) {
                    if (taiKhoanLogin.getChucVu().equals("Quản lý")) {
                        setForm(sanPham);
                    } else {
                        JOptionPane.showMessageDialog(null, "Chức năng này chỉ dùng cho quản lý");
                    }
                } else if (index == 2) {
                    setForm(donHang);
                } else if (index == 3) {
                    setForm(banHang);
                } else if (index == 4) {
                    if (taiKhoanLogin.getChucVu().equals("Quản lý")) {
                        setForm(khachHang);
                    } else {
                        JOptionPane.showMessageDialog(null, "Chức năng này chỉ dùng cho quản lý");
                    }

                } else if (index == 5) {

                    if (taiKhoanLogin.getChucVu().equals("Quản lý")) {
                        setForm(nhanVien);
                    } else {
                        JOptionPane.showMessageDialog(null, "Chức năng này chỉ dùng cho quản lý");
                    }
                } else if (index == 6) {

                    if (taiKhoanLogin.getChucVu().equals("Quản lý")) {
                        setForm(taiKhoan);
                    } else {
                        JOptionPane.showMessageDialog(null, "Chức năng này chỉ dùng cho quản lý");
                    }
                } else if (index == 7) {
                    if (taiKhoanLogin.getChucVu().equals("Quản lý")) {
                        setForm(thongKe);
                    } else {
                        JOptionPane.showMessageDialog(null, "Chức năng này chỉ dùng cho quản lý");
                    }

                } else if (index == 8) {

                    if (taiKhoanLogin.getChucVu().equals("Quản lý")) {
                        setForm(giamGia);
                    } else {
                        JOptionPane.showMessageDialog(null, "Chức năng này chỉ dùng cho quản lý");
                    }
                } else if (index == 9) {

                    if (XDialog.confirm("Thong bao", "Co chac muon thoat khong")) {
                        System.exit(0);
                    }

                }
            }
        });
    }

    private void setForm(JComponent com) {
        mainPanel.removeAll();
        mainPanel.add(com);
        mainPanel.repaint();
        mainPanel.revalidate();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panel2 = new TheStreetLablel.swing.Panel();
        panel1 = new TheStreetLablel.swing.Panel();
        menu2 = new TheStreetLablel.swing.Menu();
        mainPanel = new javax.swing.JPanel();

        javax.swing.GroupLayout panel2Layout = new javax.swing.GroupLayout(panel2);
        panel2.setLayout(panel2Layout);
        panel2Layout.setHorizontalGroup(
            panel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        panel2Layout.setVerticalGroup(
            panel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(255, 255, 255));
        setUndecorated(true);
        setPreferredSize(new java.awt.Dimension(1200, 650));

        panel1.setBackground(new java.awt.Color(255, 255, 255));

        mainPanel.setBackground(new java.awt.Color(255, 255, 255));
        mainPanel.setOpaque(false);
        mainPanel.setLayout(new java.awt.BorderLayout());

        javax.swing.GroupLayout panel1Layout = new javax.swing.GroupLayout(panel1);
        panel1.setLayout(panel1Layout);
        panel1Layout.setHorizontalGroup(
            panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel1Layout.createSequentialGroup()
                .addComponent(menu2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 1094, Short.MAX_VALUE))
        );
        panel1Layout.setVerticalGroup(
            panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(menu2, javax.swing.GroupLayout.DEFAULT_SIZE, 700, Short.MAX_VALUE)
            .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Main.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Main.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Main.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Main.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Main().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel mainPanel;
    private TheStreetLablel.swing.Menu menu2;
    private TheStreetLablel.swing.Panel panel1;
    private TheStreetLablel.swing.Panel panel2;
    // End of variables declaration//GEN-END:variables
}
