/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package TheStreetLablel.ui.bh;

import TheStreetLablel.dao.impl.GiamGiaDaoImpl;
import TheStreetLablel.model.giamgia.GiamGia;
import java.math.BigDecimal;
import java.time.LocalDate;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Admin
 */
public class ChonMaGiamGia extends javax.swing.JDialog {

    GiamGiaDaoImpl dao = new GiamGiaDaoImpl();
        GiamGiaDaoImpl giamGiaDao = new GiamGiaDaoImpl();
    public ChonMaGiamGia(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        setLocationRelativeTo(null);
        fillToTable();
    }
    String MaGiamGia;
    BigDecimal tongTien;
    
    public void fillToTable(){
        DefaultTableModel model = (DefaultTableModel) tblGiamGia.getModel();
        model.setRowCount(0);
        for(GiamGia gg : dao.findAll() ){
            model.addRow(new Object[]{
                gg.getMaGiamGia(),
                gg.getNgayBatDau(),
                gg.getNgayHetHan(),
                gg.getLoaiGiam(),
                gg.getMucGiamToiDa(),
                gg.getGiatri(),
                gg.getDieuKien(),
                gg.getTrangThai()?"Đang diễn ra":"Chưa diễn ra"
            });
        }
    }
    
    public String getMaGiamGia(){
        return MaGiamGia;
    }
    
    public void setTongTien(BigDecimal tongTien){
        this.tongTien = tongTien;
    }
    
    public  BigDecimal getTongTien(){
        return  tongTien;
    }
    
        public boolean validateGiamGia(){
        String MaGiamGia = getMaGiamGia();
        GiamGia gg = giamGiaDao.findByMa(MaGiamGia);
        BigDecimal tongTien = getTongTien();
        if(tongTien == null){
            tongTien = BigDecimal.ZERO;
        }
        if(gg == null){
            JOptionPane.showMessageDialog(this, "Không tồn tại mã giảm giá này");
            return true;
        }
        else if(LocalDate.now().isBefore(gg.getNgayBatDau())){
            JOptionPane.showMessageDialog(this, "Mã giảm giá này chưa đến ngày bắt đầu");
            return true;
        }
        else if(LocalDate.now().isAfter(gg.getNgayHetHan())){
            JOptionPane.showMessageDialog(this, "Mã giảm giá này đã hết hạn");
            return true;
        }
        else if(tongTien.compareTo(gg.getDieuKien()) < 0){
               JOptionPane.showMessageDialog(this, "Không thể áp dụng do đơn hàng chưa đủ điều kiện");
            return true;
           }
        return false;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tblGiamGia = new javax.swing.JTable();
        txtTimKiem = new javax.swing.JTextField();
        btnTimKiem = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        tblGiamGia.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Mã giảm giá", "Ngày bắt đầu", "Ngày hết hạn", "Loại giảm", "Mức giảm tối đa", "Giá trị", "Điều kiện", "Trạng thái"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblGiamGia.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblGiamGiaMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblGiamGia);

        btnTimKiem.setText("Tìm kiếm");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1)
            .addGroup(layout.createSequentialGroup()
                .addGap(125, 125, 125)
                .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 374, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnTimKiem)
                .addContainerGap(167, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 8, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnTimKiem))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 177, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void tblGiamGiaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblGiamGiaMouseClicked
                if(evt.getClickCount() == 2){
            int row = tblGiamGia.getSelectedRow();
            MaGiamGia = tblGiamGia.getValueAt(row, 0).toString();
            if(validateGiamGia()){
                MaGiamGia = null;
                return;
            }
            this.dispose();
                }
    }//GEN-LAST:event_tblGiamGiaMouseClicked

    /**
     * @param args the command line arguments
     */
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
            java.util.logging.Logger.getLogger(ChonMaGiamGia.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ChonMaGiamGia.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ChonMaGiamGia.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ChonMaGiamGia.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                ChonMaGiamGia dialog = new ChonMaGiamGia(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnTimKiem;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblGiamGia;
    private javax.swing.JTextField txtTimKiem;
    // End of variables declaration//GEN-END:variables
}
