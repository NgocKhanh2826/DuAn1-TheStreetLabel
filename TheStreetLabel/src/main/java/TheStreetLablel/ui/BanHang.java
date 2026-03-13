package TheStreetLablel.ui;

import TheStreetLablel.dao.GioHangDAO;
import TheStreetLablel.dao.impl.GiamGiaDaoImpl;
import TheStreetLablel.dao.impl.HoaDonChiTietDAOImpl;
import TheStreetLablel.dao.impl.HoaDonDAOImpl;
import TheStreetLablel.dao.impl.SanPhamChiTietImpl;
import TheStreetLablel.model.DanhNhap.DangNhap;
import TheStreetLablel.model.SanPhamBanHang;
import TheStreetLablel.model.giamgia.GiamGia;
import TheStreetLablel.model.hoadon.HoaDon;
import TheStreetLablel.model.hoadon.HoaDonChiTiet;
import TheStreetLablel.model.sanpham.SanPhamChiTiet;
import TheStreetLablel.ui.bh.ChonKhachHangUi;
import TheStreetLablel.ui.bh.ChonMaGiamGia;
import TheStreetLablel.ui.bh.hoaDonUi;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;

public class BanHang extends javax.swing.JPanel {

    HoaDonDAOImpl daoHD = new HoaDonDAOImpl();
    HoaDonChiTietDAOImpl daoHDCT = new HoaDonChiTietDAOImpl();
    GioHangDAO dao = new GioHangDAO();
    List<SanPhamBanHang> list = new ArrayList<>();
    GiamGiaDaoImpl giamGiaDao = new GiamGiaDaoImpl();
    SanPhamChiTietImpl daoSPCT = new SanPhamChiTietImpl();
    

    public BanHang(DangNhap tkDangNhap) {
        initComponents();
        jlbNgayMua.setText(LocalDate.now().toString());
        txtMaNhanVien.setText(tkDangNhap.getMaNhanVien());
        txtMaNhanVien.setEditable(false);
        fillTableSP(dao.getAll());
        btnThemVaoGioHang.setEnabled(false);
        btnSave.setEnabled(false);
        btnThanhToan.setEnabled(false);
        btnThemVaoGioHang.setEnabled(false);
        fillTableHoaDonTam();

    }

    public HoaDonChiTiet getForm(int row) {
        BigDecimal giaBan = (BigDecimal) tblGioHang.getValueAt(row, 4);
        int soLuong = Integer.parseInt(tblGioHang.getValueAt(row, 3).toString());
        String maHD = txtMaKhachHang.getText();
        String maSPCT = tblGioHang.getValueAt(row, 2).toString();
        return new HoaDonChiTiet(
                String.valueOf(tblGioHang.getValueAt(row, 0)),
                giaBan,
                soLuong,
                maHD,
                maSPCT
        );
    }

    public void fillTableSP(List<SanPhamBanHang> danhSach) {
        DefaultTableModel model = (DefaultTableModel) tblSanPham.getModel();
        model.setRowCount(0);
        for (SanPhamBanHang sp : danhSach) {
            model.addRow(new Object[]{sp.getMaSanPhamCT(), sp.getTenSanPham(), sp.getSize(), sp.getMauSac(), sp.getGiaBan(), sp.getSoLuong(), sp.getTenThuongHieu()});
        }
    }
    List<HoaDonChiTiet> listHDCT = new ArrayList<>();
    List<String> listMaDaXoa = new ArrayList<>();

    public List<HoaDonChiTiet> getFormGioHang(int soLuong) {

        int row = tblSanPham.getSelectedRow();

        BigDecimal giaSp = dao.getAll().get(row).getGiaBan();
        BigDecimal dongia = giaSp.multiply(BigDecimal.valueOf(soLuong));
        String maSPCT = tblSanPham.getValueAt(row, 0).toString();
        String maHD = genMaHD();
        String maHDCT;

        if (!listMaDaXoa.isEmpty()) {
            maHDCT = listMaDaXoa.get(0);
            listMaDaXoa.remove(0);
        } else if (!listHDCT.isEmpty()) {
            String maCu = listHDCT.get(listHDCT.size() - 1).getMaHoaDonCT();
            int so = Integer.parseInt(maCu.substring(4));
            so++;
            maHDCT = String.format("HDCT%02d", so);
        } else {
            maHDCT = genMaHDCT();
        }

        boolean daTonTai = false;

        for (HoaDonChiTiet hdct : listHDCT) {
            if (maSPCT.equals(hdct.getMaSanPhamCT())) {
                hdct.setTongSoLuongSP(hdct.getTongSoLuongSP() + soLuong);
                hdct.setDonGia(hdct.getDonGia().add(dongia));
                daTonTai = true;
                break;
            }
        }

        if (!daTonTai) {
            listHDCT.add(new HoaDonChiTiet(maHDCT, dongia, soLuong, maHD, maSPCT));
        }

        return listHDCT;
    }

    public void fillTableGioHang(List<HoaDonChiTiet> danhsach) {
        DefaultTableModel model = (DefaultTableModel) tblGioHang.getModel();
        model.setRowCount(0);
        for (HoaDonChiTiet hd : danhsach) {
            model.addRow(new Object[]{hd.getMaHoaDonCT(), hd.getMaHoaDon(), hd.getMaSanPhamCT(), hd.getTongSoLuongSP(), hd.getDonGia()});
        }
    }

    public String genMaHD() {
        String maMoi = "HD01";
        String maCu = daoHD.getMaMax().getMaHoaDon();
        if (!maCu.isEmpty()) {
            int so = Integer.parseInt(maCu.substring(2));
            so++;
            maMoi = String.format("HD%02d", so);
        }
        return maMoi;
    }

    public String genMaHDCT() {
        String maMoi = "HDCT01";
        String maCu = daoHDCT.getMaMax().getMaHoaDonCT();
        if (!maCu.isEmpty()) {
            int so = Integer.parseInt(maCu.substring(4));
            so++;
            maMoi = String.format("HDCT%02d", so);
        }
        return maMoi;
    }

    public BigDecimal tinhTienHang() {
        BigDecimal tongTien = BigDecimal.ZERO;
        for (HoaDonChiTiet hdct : listHDCT) {
            tongTien = tongTien.add(hdct.getDonGia());
        }
        return tongTien;
    }

    public BigDecimal soTienGiam() {
        String MaGiamGia = maGiamGiaDaChon;
        BigDecimal soTienGiam = BigDecimal.ZERO;
        if (MaGiamGia == null) {
            return soTienGiam;
        } else {
            GiamGia gg = giamGiaDao.findByMa(MaGiamGia);
            BigDecimal tongTien = tinhTienHang();
            if(gg == null){
                return soTienGiam;
            }
            {
            if (gg.getLoaiGiam().equals("%")) {
                soTienGiam = tongTien.multiply(gg.getGiatri()).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
                if (soTienGiam.compareTo(gg.getMucGiamToiDa()) > 0) {
                    soTienGiam = gg.getMucGiamToiDa();
                }
                return soTienGiam;
            }
            if (gg.getLoaiGiam().equals("Tiền")) {
                soTienGiam = gg.getGiatri();
                return soTienGiam;
            }
            }
        }
        return soTienGiam;
    }

    private void capNhatTrangThaiButton() {
        if (rdoDaThanhToan.isSelected() && !listHDCT.isEmpty()) {
            btnThanhToan.setEnabled(true);
            btnSave.setEnabled(false);
        } else if (rdoChoThanhToan.isSelected()) {
            btnThanhToan.setEnabled(false);
            btnSave.setEnabled(true);
        }
    }

    public HoaDon getHoaDon() {
        return new HoaDon(
                txtMaHD.getText(),
                LocalDate.parse(jlbNgayMua.getText()),
                tinhTienHang(),
                soTienGiam(),
                tinhTienHang().subtract(soTienGiam()),
                rdoDaThanhToan.isSelected() ? 1 : 0,
                txtMaGiamGia.getText().trim().isEmpty()?null:txtMaGiamGia.getText(),
                txtMaNhanVien.getText(),
                txtMaKhachHang.getText());
    }

    public boolean validateGiamGia() {
        String MaGiamGia = maGiamGiaDaChon;
        GiamGia gg = giamGiaDao.findByMa(MaGiamGia);
        BigDecimal tongTien = tinhTienHang();

        if (gg == null) {
            JOptionPane.showMessageDialog(this, "Không tồn tại mã giảm giá này");
            return true;
        } else if (LocalDate.now().isBefore(gg.getNgayBatDau())) {
            JOptionPane.showMessageDialog(this, "Mã giảm giá này chưa đến ngày bắt đầu");
            return true;
        } else if (LocalDate.now().isAfter(gg.getNgayHetHan())) {
            JOptionPane.showMessageDialog(this, "Mã giảm giá này đã hết hạn");
            return true;
        } else if (tongTien.compareTo(gg.getDieuKien()) < 0) {
            JOptionPane.showMessageDialog(this, "Không thể áp dụng do đơn hàng chưa đủ điều kiện");
            return true;
        }
        return false;
    }

    public void fillTableHoaDonTam() {
        DefaultTableModel model = (DefaultTableModel) tblHoaDonTam.getModel();
        model.setRowCount(0);
        for (HoaDon hd : daoHD.getHDChuaTT()) {
            model.addRow(new Object[]{
                hd.getMaHoaDon(), hd.getMaNhanVien(), hd.getSoTienSauKhiGiam(), "Chưa thanh toán"
            });
        }

    }

    public boolean checkHD() {
        String maHD = txtMaHD.getText();
        if (daoHD.checkHD(maHD) == null) {
            return false;
        }
        return true;
    }
    String maGiamGiaDaChon;
    
    public void xuLy(){
        String timKiem = txtTimKiem.getText();
            System.out.println("Đang tìm: " + timKiem);
        fillTableSP(dao.findByMa(timKiem));
    }
    

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        btnThanhToan = new javax.swing.JButton();
        btnSave = new javax.swing.JToggleButton();
        tblTaoDonHang = new javax.swing.JButton();
        btnTimKiem = new javax.swing.JButton();
        btnThemVaoGioHang = new javax.swing.JButton();
        txtTimKiem = new javax.swing.JTextField();
        btnCapNhapDonHang = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jlbTongTienHang = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jlbSoTienGiam = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jlbKhachCanTra = new javax.swing.JLabel();
        rdoDaThanhToan = new javax.swing.JRadioButton();
        jLabel8 = new javax.swing.JLabel();
        rdoChoThanhToan = new javax.swing.JRadioButton();
        jPanel3 = new javax.swing.JPanel();
        txtMaNhanVien = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jlbNgayMua = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        txtMaHD = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtMaKhachHang = new javax.swing.JTextField();
        jLabel15 = new javax.swing.JLabel();
        txtMaGiamGia = new javax.swing.JTextField();
        btnApDung = new javax.swing.JButton();
        btnChonKhachHang = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jlbTenKhachHang = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jlbSoDienThoai = new javax.swing.JLabel();
        btnXoaKhoiGioHang = new javax.swing.JButton();
        btnLamMoi = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblSanPham = new javax.swing.JTable();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblHoaDonTam = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblGioHang = new javax.swing.JTable();

        setBackground(new java.awt.Color(255, 255, 255));
        setPreferredSize(new java.awt.Dimension(955, 650));

        btnThanhToan.setText("Thanh toán");
        btnThanhToan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThanhToanActionPerformed(evt);
            }
        });

        btnSave.setText("Lưu");
        btnSave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSaveActionPerformed(evt);
            }
        });

        tblTaoDonHang.setText("Tạo đơn hàng");
        tblTaoDonHang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tblTaoDonHangActionPerformed(evt);
            }
        });

        btnTimKiem.setText("Tìm");
        btnTimKiem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTimKiemActionPerformed(evt);
            }
        });

        btnThemVaoGioHang.setText("Thêm vào giỏ hàng");
        btnThemVaoGioHang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThemVaoGioHangActionPerformed(evt);
            }
        });

        btnCapNhapDonHang.setText("Cập nhật đơn hàng");
        btnCapNhapDonHang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCapNhapDonHangActionPerformed(evt);
            }
        });

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setBorder(javax.swing.BorderFactory.createTitledBorder("Chi tiết"));

        jLabel6.setText("Tổng giá trị đơn");

        jlbTongTienHang.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jlbTongTienHang.setForeground(java.awt.Color.red);

        jLabel7.setText("Số tiền giảm");

        jlbSoTienGiam.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jlbSoTienGiam.setForeground(java.awt.Color.red);

        jLabel4.setText("Tổng tiền thanh toán");

        jlbKhachCanTra.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jlbKhachCanTra.setForeground(java.awt.Color.red);

        buttonGroup1.add(rdoDaThanhToan);
        rdoDaThanhToan.setText("Thanh toán ngay");
        rdoDaThanhToan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rdoDaThanhToanActionPerformed(evt);
            }
        });

        jLabel8.setText("Trạng thái");

        buttonGroup1.add(rdoChoThanhToan);
        rdoChoThanhToan.setText("Chờ thanh toán");
        rdoChoThanhToan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rdoChoThanhToanActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(jLabel6)
                        .addGap(18, 18, 18)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(jlbSoTienGiam, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jlbTongTienHang, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(26, 26, 26))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(jLabel8)
                                .addGap(32, 32, 32)
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(rdoChoThanhToan)
                                    .addComponent(rdoDaThanhToan)))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(jLabel4)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jlbKhachCanTra, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel7))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(8, 8, 8)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jlbTongTienHang, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, 27, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 16, Short.MAX_VALUE)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jlbSoTienGiam, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, 27, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jlbKhachCanTra, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, 23, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(rdoDaThanhToan)
                    .addComponent(jLabel8))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(rdoChoThanhToan)
                .addContainerGap())
        );

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder("Thông tin chung"));

        jLabel9.setText("Mã nhân viên");

        jLabel13.setText("Ngày mua");

        jLabel14.setText("Mã khách hàng");

        jLabel5.setText("Mã hóa đơn");

        jLabel15.setText("Mã giảm giá");

        btnApDung.setText("Áp dụng");
        btnApDung.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnApDungActionPerformed(evt);
            }
        });

        btnChonKhachHang.setText("Chọn KH");
        btnChonKhachHang.setToolTipText("");
        btnChonKhachHang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnChonKhachHangActionPerformed(evt);
            }
        });

        jLabel1.setText("Tên Khách hàng");

        jlbTenKhachHang.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N

        jLabel2.setText("Số điện thoại");

        jlbSoDienThoai.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel15)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(txtMaGiamGia, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnApDung))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel14, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(12, 12, 12)
                                .addComponent(txtMaKhachHang, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnChonKhachHang))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel5, javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel13, javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel9, javax.swing.GroupLayout.Alignment.LEADING))
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addGap(9, 9, 9)
                                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jlbNgayMua, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(txtMaHD, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jlbTenKhachHang, javax.swing.GroupLayout.PREFERRED_SIZE, 154, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(txtMaNhanVien, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(jlbSoDienThoai, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addContainerGap())))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(txtMaNhanVien, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel13, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jlbNgayMua, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(10, 10, 10)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtMaHD, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel14)
                    .addComponent(txtMaKhachHang)
                    .addComponent(btnChonKhachHang))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jlbTenKhachHang, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jlbSoDienThoai, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel15)
                    .addComponent(txtMaGiamGia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnApDung))
                .addContainerGap())
        );

        btnXoaKhoiGioHang.setText("Xóa khỏi giỏ hàng");
        btnXoaKhoiGioHang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXoaKhoiGioHangActionPerformed(evt);
            }
        });

        btnLamMoi.setText("Làm mới giỏ hàng");
        btnLamMoi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLamMoiActionPerformed(evt);
            }
        });

        tblSanPham.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã sản phẩm CT", "Tên sản phẩm", "Size", "Màu sắc", "Giá bán", "Số lượng", "Thương hiệu"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblSanPham.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblSanPhamMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblSanPham);

        tblHoaDonTam.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã HĐ", "Mã NV", "Tổng tiền", "Trạng thái"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane3.setViewportView(tblHoaDonTam);
        if (tblHoaDonTam.getColumnModel().getColumnCount() > 0) {
            tblHoaDonTam.getColumnModel().getColumn(0).setResizable(false);
            tblHoaDonTam.getColumnModel().getColumn(1).setResizable(false);
            tblHoaDonTam.getColumnModel().getColumn(2).setResizable(false);
            tblHoaDonTam.getColumnModel().getColumn(3).setResizable(false);
        }

        tblGioHang.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã HDCT", "Mã HD", "Mã SPCT", "Số lượng", "Đơn giá"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblGioHang.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblGioHangMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tblGioHang);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(btnLamMoi, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnXoaKhoiGioHang))
                            .addComponent(btnCapNhapDonHang, javax.swing.GroupLayout.Alignment.TRAILING))
                        .addGap(31, 31, 31))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 681, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 681, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 681, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 308, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnTimKiem)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnThemVaoGioHang)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, 277, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addComponent(tblTaoDonHang)
                        .addGap(18, 18, 18)
                        .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(58, 58, 58)
                        .addComponent(btnThanhToan, javax.swing.GroupLayout.PREFERRED_SIZE, 154, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(25, 25, 25))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnXoaKhoiGioHang)
                            .addComponent(btnLamMoi))
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnCapNhapDonHang)
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnTimKiem)
                            .addComponent(btnThemVaoGioHang)))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(tblTaoDonHang)
                            .addComponent(btnSave))
                        .addGap(18, 18, 18)
                        .addComponent(btnThanhToan, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(68, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void tblTaoDonHangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tblTaoDonHangActionPerformed
        jlbNgayMua.setText(LocalDate.now().toString());
        txtMaKhachHang.setText("KH00");
        jlbSoDienThoai.setText("0000000000");
        jlbTenKhachHang.setText("Khách lẻ");
        BigDecimal tongTien = tinhTienHang();
        BigDecimal soTienGiam;
        String maGiamGia = maGiamGiaDaChon;
        if (maGiamGia == null) {
            soTienGiam = BigDecimal.ZERO;
        } else {
            soTienGiam = soTienGiam();
        }
        txtMaHD.setText(genMaHD());
        NumberFormat vnFormat = NumberFormat.getCurrencyInstance(new Locale("vi", "VN"));
        jlbSoTienGiam.setText(vnFormat.format(soTienGiam));
        jlbTongTienHang.setText(vnFormat.format(tongTien));
        jlbKhachCanTra.setText(vnFormat.format(tongTien));
    }//GEN-LAST:event_tblTaoDonHangActionPerformed

    private void btnThemVaoGioHangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemVaoGioHangActionPerformed
     int row = tblSanPham.getSelectedRow();
     if(Integer.valueOf(tblSanPham.getValueAt(row, 5).toString()) <= 0){
         JOptionPane.showMessageDialog(this, "Sản phẩm này đã hết hàng");
         return;
     }
        String checkInput = JOptionPane.showInputDialog(this, "Hãy nhập số lượng:");
        
        if (checkInput != null && !checkInput.trim().isEmpty()) {
            try {
                Integer input = Integer.valueOf(checkInput.trim());
                
                SanPhamBanHang spbh = dao.getAll().get(row);
                if(spbh.getSoLuong() < input){
                    JOptionPane.showMessageDialog(this, "Sản phẩm này chỉ còn: "+spbh.getSoLuong()+" sản phẩm");
                    input = spbh.getSoLuong();
                    tblSanPham.setValueAt(0, row, 5);
                }
                int soLuong = spbh.getSoLuong() - input;
                tblSanPham.setValueAt(soLuong, row, 5);
                BigDecimal soTienGiam;
                String maGiamGia = maGiamGiaDaChon;
                if (maGiamGia == null) {
                    soTienGiam = BigDecimal.ZERO;
                } else {
                    soTienGiam = soTienGiam();
                }
                getFormGioHang(input);
                fillTableGioHang(listHDCT);
                BigDecimal tongTien = tinhTienHang();
                NumberFormat vnFormat = NumberFormat.getCurrencyInstance(new Locale("vi", "VN"));
                jlbTongTienHang.setText(vnFormat.format(tongTien));
                BigDecimal soTienCanTra = tongTien.add(soTienGiam);
                jlbKhachCanTra.setText(vnFormat.format(soTienCanTra));
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập đúng định dạng số nguyên!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
        capNhatTrangThaiButton();
    }//GEN-LAST:event_btnThemVaoGioHangActionPerformed

    private void btnApDungActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnApDungActionPerformed
        txtMaGiamGia.setText("");
        JFrame parentFrame = (JFrame) SwingUtilities.getWindowAncestor(this);
        ChonMaGiamGia dialog = new ChonMaGiamGia(parentFrame, true);
        dialog.setTongTien(tinhTienHang());
        dialog.setVisible(true);

        BigDecimal soTienGiam;
        maGiamGiaDaChon = dialog.getMaGiamGia();
        if(maGiamGiaDaChon == null){
            maGiamGiaDaChon = "";
        }
        txtMaGiamGia.setText(maGiamGiaDaChon);
        if (maGiamGiaDaChon == null) {
            soTienGiam = BigDecimal.ZERO;
        } else {
            soTienGiam = soTienGiam();
        }
        BigDecimal tongTien = tinhTienHang();
        NumberFormat vnFormat = NumberFormat.getCurrencyInstance(new Locale("vi", "VN"));
        BigDecimal soTienThanhToan = tongTien.subtract(soTienGiam);
        jlbSoTienGiam.setText(vnFormat.format(soTienGiam));
        jlbKhachCanTra.setText(vnFormat.format(soTienThanhToan));


    }//GEN-LAST:event_btnApDungActionPerformed

    private void rdoDaThanhToanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdoDaThanhToanActionPerformed
        capNhatTrangThaiButton();
    }//GEN-LAST:event_rdoDaThanhToanActionPerformed

    private void rdoChoThanhToanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdoChoThanhToanActionPerformed
        capNhatTrangThaiButton();
    }//GEN-LAST:event_rdoChoThanhToanActionPerformed

    private void btnThanhToanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThanhToanActionPerformed
        HoaDon entity = getHoaDon();

        if (checkHD()) {
            daoHD.updateStatus(txtMaHD.getText(), true);
            JOptionPane.showMessageDialog(this, "Thanh toán thành công", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
        } else {
            daoHD.create(entity);
            for (HoaDonChiTiet hdct : listHDCT) {
                daoHDCT.create(hdct);
            }
            JOptionPane.showMessageDialog(this, "Thanh toán thành công", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
        }
        Integer soLuong = 0;
        for (HoaDonChiTiet hdct : listHDCT) {
            soLuong = daoSPCT.findByMaSPCT(hdct.getMaSanPhamCT()).getSoLuong() - hdct.getTongSoLuongSP();
            daoSPCT.updateSoLuong(hdct.getMaSanPhamCT(), soLuong);
        }
        
    String maHD = txtMaHD.getText(); 


    hoaDonUi hd = new hoaDonUi(maHD);
    hd.setVisible(true);

 
    hd.exportHoaDon();
        

        txtMaNhanVien.setText("");
        txtMaKhachHang.setText("");
        jlbNgayMua.setText("");
        txtMaHD.setText("");
        txtMaGiamGia.setText("");
        jlbTongTienHang.setText("");
        jlbSoTienGiam.setText("");
        jlbKhachCanTra.setText("");
        rdoChoThanhToan.setSelected(false);
        rdoDaThanhToan.setSelected(false);
        jlbTenKhachHang.setText("");
        jlbSoDienThoai.setText("");
        listHDCT.clear();
        fillTableGioHang(listHDCT);
        fillTableHoaDonTam();
        fillTableSP(dao.getAll());
    }//GEN-LAST:event_btnThanhToanActionPerformed

    private void btnXoaKhoiGioHangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaKhoiGioHangActionPerformed
        int row = tblGioHang.getSelectedRow();
        String maXoa = tblGioHang.getValueAt(row, 0).toString();
        listMaDaXoa.add(maXoa);
        listHDCT.remove(row);
        BigDecimal tongTien = tinhTienHang();
        NumberFormat vnFormat = NumberFormat.getCurrencyInstance(new Locale("vi", "VN"));
        BigDecimal soTienGiam = soTienGiam();
        if (soTienGiam != BigDecimal.ZERO) {
            if (validateGiamGia()) {
                txtMaGiamGia.setText("");
                soTienGiam = BigDecimal.ZERO;
            }
        }
        BigDecimal soTienThanhToan = tongTien.subtract(soTienGiam);

        jlbTongTienHang.setText(vnFormat.format(tongTien));
        jlbSoTienGiam.setText(vnFormat.format(soTienGiam));
        jlbKhachCanTra.setText(vnFormat.format(soTienThanhToan));
        fillTableGioHang(listHDCT);
        JOptionPane.showMessageDialog(this, "Xóa thành công");
    }//GEN-LAST:event_btnXoaKhoiGioHangActionPerformed

    private void btnLamMoiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLamMoiActionPerformed
        listHDCT.clear();
        BigDecimal soTienGiam = soTienGiam();
        if(validateGiamGia()){
            soTienGiam = BigDecimal.ZERO;
            txtMaGiamGia.setText("");
        }
        BigDecimal tongTien = tinhTienHang();
        NumberFormat vnFormat = NumberFormat.getCurrencyInstance(new Locale("vi", "VN"));
        
        BigDecimal soTienThanhToan = tongTien.subtract(soTienGiam);

        jlbTongTienHang.setText(vnFormat.format(tongTien));
        jlbSoTienGiam.setText(vnFormat.format(soTienGiam));
        jlbKhachCanTra.setText(vnFormat.format(soTienThanhToan));
        fillTableGioHang(listHDCT);
        JOptionPane.showMessageDialog(this, "Làm mới thành công");
    }//GEN-LAST:event_btnLamMoiActionPerformed

    private void tblGioHangMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblGioHangMouseClicked
        Integer selectedRow = tblGioHang.getSelectedRow();
        btnXoaKhoiGioHang.setEnabled(selectedRow != -1);
    }//GEN-LAST:event_tblGioHangMouseClicked

    private void tblSanPhamMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblSanPhamMouseClicked
        Integer selectedRow = tblSanPham.getSelectedRow();
        btnThemVaoGioHang.setEnabled(selectedRow != -1);
    }//GEN-LAST:event_tblSanPhamMouseClicked

    private void btnSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveActionPerformed
        HoaDon entity = getHoaDon();
        daoHD.create(entity);
        for (HoaDonChiTiet hdct : listHDCT) {
            daoHDCT.create(hdct);
        }
        fillTableHoaDonTam();
        JOptionPane.showMessageDialog(this, "Lưu thành công");
        txtMaNhanVien.setText("");
        txtMaKhachHang.setText("");
        jlbNgayMua.setText("");
        txtMaHD.setText("");
        txtMaGiamGia.setText("");
        jlbTongTienHang.setText("");
        jlbSoTienGiam.setText("");
        jlbKhachCanTra.setText("");
        rdoChoThanhToan.setSelected(false);
        listHDCT.clear();
        fillTableGioHang(listHDCT);
        fillTableHoaDonTam();
        fillTableSP(dao.getAll());
    }//GEN-LAST:event_btnSaveActionPerformed

    private void btnCapNhapDonHangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCapNhapDonHangActionPerformed
        int row = tblHoaDonTam.getSelectedRow();
        HoaDon hd = daoHD.getHDChuaTT().get(row);
        txtMaNhanVien.setText(hd.getMaNhanVien());
        txtMaKhachHang.setText(hd.getMaKhachHang());
        jlbNgayMua.setText(String.valueOf(hd.getNgayMua()));
        txtMaHD.setText(hd.getMaHoaDon());
        if (hd.getMaGiamGia() == null) {
            txtMaGiamGia.setText("");
        } else {
            txtMaGiamGia.setText(hd.getMaGiamGia());
        }
        NumberFormat vnFormat = NumberFormat.getCurrencyInstance(new Locale("vi", "VN"));
        jlbTongTienHang.setText(vnFormat.format((hd.getSoTienTamTinh())));
        jlbSoTienGiam.setText(vnFormat.format((hd.getSoTienDuocGiam())));
        jlbKhachCanTra.setText(vnFormat.format((hd.getSoTienSauKhiGiam())));
        rdoChoThanhToan.setSelected(true);
        listHDCT.clear();
        for (HoaDonChiTiet hdct : daoHDCT.getHDCT(hd.getMaHoaDon())) {
            listHDCT.add(hdct);
        }
        fillTableGioHang(listHDCT);
    }//GEN-LAST:event_btnCapNhapDonHangActionPerformed

    private void btnChonKhachHangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnChonKhachHangActionPerformed
        JFrame parentFrame = (JFrame) SwingUtilities.getWindowAncestor(this);
        ChonKhachHangUi dialog = new ChonKhachHangUi(parentFrame, true);
        dialog.setVisible(true);
        String MaKhachDuocChon = dialog.getMaKhachHang();
        String HoTenKhachHang = dialog.getHoTenKhachHang();
        String SoDienThoai = dialog.getSoDienThoai();

        if (MaKhachDuocChon != null) {
            txtMaKhachHang.setText(MaKhachDuocChon);
            jlbSoDienThoai.setText(SoDienThoai);
            jlbTenKhachHang.setText(HoTenKhachHang);
        }

    }//GEN-LAST:event_btnChonKhachHangActionPerformed

    private void btnTimKiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTimKiemActionPerformed
       String maSP =  txtTimKiem.getText();
        fillTableSP(dao.findByMa(maSP));
    }//GEN-LAST:event_btnTimKiemActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnApDung;
    private javax.swing.JButton btnCapNhapDonHang;
    private javax.swing.JButton btnChonKhachHang;
    private javax.swing.JButton btnLamMoi;
    private javax.swing.JToggleButton btnSave;
    private javax.swing.JButton btnThanhToan;
    private javax.swing.JButton btnThemVaoGioHang;
    private javax.swing.JButton btnTimKiem;
    private javax.swing.JButton btnXoaKhoiGioHang;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JLabel jlbKhachCanTra;
    private javax.swing.JLabel jlbNgayMua;
    private javax.swing.JLabel jlbSoDienThoai;
    private javax.swing.JLabel jlbSoTienGiam;
    private javax.swing.JLabel jlbTenKhachHang;
    private javax.swing.JLabel jlbTongTienHang;
    private javax.swing.JRadioButton rdoChoThanhToan;
    private javax.swing.JRadioButton rdoDaThanhToan;
    private javax.swing.JTable tblGioHang;
    private javax.swing.JTable tblHoaDonTam;
    private javax.swing.JTable tblSanPham;
    private javax.swing.JButton tblTaoDonHang;
    private javax.swing.JTextField txtMaGiamGia;
    private javax.swing.JTextField txtMaHD;
    private javax.swing.JTextField txtMaKhachHang;
    private javax.swing.JTextField txtMaNhanVien;
    private javax.swing.JTextField txtTimKiem;
    // End of variables declaration//GEN-END:variables
}
