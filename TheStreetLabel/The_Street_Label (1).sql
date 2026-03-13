
CREATE DATABASE The_Street_Label
GO
USE The_Street_Label
GO



ALTER DATABASE The_Street_Label SET SINGLE_USER WITH ROLLBACK IMMEDIATE;
DROP DATABASE The_Street_Label;

CREATE TABLE DeGiay (
    MaDeGiay NVARCHAR(10) PRIMARY KEY,
    LoaiDeGiay NVARCHAR(50) NOT NULL UNIQUE
);
GO

CREATE TABLE ThuongHieu (
    MaThuongHieu NVARCHAR(10) PRIMARY KEY,
    TenThuongHieu NVARCHAR(50) NOT NULL UNIQUE
);
GO

CREATE TABLE Size (
    MaSize NVARCHAR(10) PRIMARY KEY,
    Size NVARCHAR(10) NOT NULL UNIQUE
);
GO

CREATE TABLE MauSac (
    MaMauSac NVARCHAR(10) PRIMARY KEY,
    MauSac NVARCHAR(50) NOT NULL UNIQUE
);
GO

CREATE TABLE KieuDang (
    MaKieuDang NVARCHAR(10) PRIMARY KEY,
    KieuDang NVARCHAR(50) NOT NULL UNIQUE
);
GO

CREATE TABLE XuatXu (
    MaXuatXu NVARCHAR(10) PRIMARY KEY,
    XuatXu NVARCHAR(50) NOT NULL UNIQUE
);
GO

CREATE TABLE KHACHANG(
	MaKhachHang NVARCHAR(10) PRIMARY KEY NOT NULL,
	TenKhachHang NVARCHAR(40) NOT NULL,
	GioiTinh BIT NOT NULL,
	SoDienThoai NVARCHAR(10) NOT NULL UNIQUE,
	Email NVARCHAR(40) NOT NULL UNIQUE,
	TrangThai BIT NOT NULL
)



GO


CREATE TABLE GiamGia (
    MaGiamGia NVARCHAR(20) PRIMARY KEY,
    NgayBatDau DATE NOT NULL,
    NgayHetHan DATE NOT NULL,
    LoaiGiam NVARCHAR(10) NOT NULL,
    MucGiamToiDa DECIMAL(18, 2), 
    GiaTri DECIMAL(18, 2) NOT NULL,
    DieuKien DECIMAL(18, 2) NOT NULL,
    TrangThai BIT NOT NULL
);

GO

CREATE TABLE NHANVIEN(
	MaNhanVien NVARCHAR(10) PRIMARY KEY NOT NULL,
	HoTenNhanVien NVARCHAR(40) NOT NULL,
	GioiTinh BIT NOT NULL,
	NgaySinh DATE NOT NULL,
	SoDienThoai NVARCHAR(10) NOT NULL UNIQUE,
	Email NVARCHAR(40) NOT NULL UNIQUE,
	TrangThai BIT NOT NULL,
	ChucVu NVARCHAR(10) NOT NULL,
	MaQL NVARCHAR(10)  NULL,
	FOREIGN KEY (MaQL) REFERENCES NHANVIEN(MaNhanVien)
)


GO


CREATE TABLE TAIKHOAN(
	MaTaiKhoan NVARCHAR(20) PRIMARY KEY NOT NULL,
    UserName VARCHAR(50) NOT NULL UNIQUE,
    Password VARCHAR(255) NOT NULL,
    TrangThai BIT NOT NULL,
	MaNhanVien NVARCHAR(10) UNIQUE NOT NULL,
    FOREIGN KEY (MaNhanVien) REFERENCES NHANVIEN(MaNhanVien)
)





GO

CREATE TABLE SanPham (
    MaSanPham NVARCHAR(15) PRIMARY KEY,
    TenSanPham NVARCHAR(100) NOT NULL,
    GiaBan DECIMAL(18,2) NOT NULL,
    MoTa NVARCHAR(500),
    MaDeGiay NVARCHAR(10) NOT NULL,
    MaXuatXu NVARCHAR(10) NOT NULL,
    MaThuongHieu NVARCHAR(10) NOT NULL,
    MaKieuDang NVARCHAR(10) NOT NULL,
    FOREIGN KEY (MaDeGiay) REFERENCES DeGiay(MaDeGiay),
    FOREIGN KEY (MaXuatXu) REFERENCES XuatXu(MaXuatXu),
    FOREIGN KEY (MaThuongHieu) REFERENCES ThuongHieu(MaThuongHieu),
    FOREIGN KEY (MaKieuDang) REFERENCES KieuDang(MaKieuDang)
);
GO


GO

CREATE TABLE SanPhamChiTiet (
    MaSanPhamCT NVARCHAR(15) PRIMARY KEY,
    MaSanPham NVARCHAR(15) NOT NULL,
    TrangThai BIT NOT NULL,
    SoLuong INT NOT NULL,
    MaMauSac NVARCHAR(10) NOT NULL,
    MaSize NVARCHAR(10) NOT NULL,
    FOREIGN KEY (MaSanPham) REFERENCES SanPham(MaSanPham),
    FOREIGN KEY (MaMauSac) REFERENCES MauSac(MaMauSac),
    FOREIGN KEY (MaSize) REFERENCES Size(MaSize),
    UNIQUE (MaSanPham, MaMauSac, MaSize)
);

GO
CREATE TABLE HOADON (
    MaHoaDon NVARCHAR(15) PRIMARY KEY,
    NgayMua DATE NOT NULL,
    SoTienTamTinh DECIMAL(18,2) NOT NULL,
    SoTienDuocGiam DECIMAL(18,2) NOT NULL,
    SoTienSauKhiGiam DECIMAL(18,2) NOT NULL,
    TrangThai INT NOT NULL, 
    MaGiamGia NVARCHAR(20),
    MaNhanVien NVARCHAR(10) NOT NULL,
    MaKhachHang NVARCHAR(10) NOT NULL,
    FOREIGN KEY (MaGiamGia) REFERENCES GIAMGIA(MaGiamGia),
    FOREIGN KEY (MaNhanVien) REFERENCES NHANVIEN(MaNhanVien),
    FOREIGN KEY (MaKhachHang) REFERENCES KHACHANG(MaKhachHang)
);



CREATE TABLE HOADONCHITIET (
    MaHoaDonCT NVARCHAR(15) PRIMARY KEY,
    DonGia DECIMAL(18,2) NOT NULL,
    TongSoLuongSP INT NOT NULL,
    MaHoaDon NVARCHAR(15) NOT NULL,
    MaSanPhamCT NVARCHAR(15) NOT NULL,
    FOREIGN KEY (MaHoaDon) REFERENCES HOADON(MaHoaDon),
    FOREIGN KEY (MaSanPhamCT) REFERENCES SanPhamChiTiet(MaSanPhamCT),
	UNIQUE (MaHoaDon, MaSanPhamCT)
);




-- DeGiay
INSERT INTO DeGiay VALUES
('DE01', N'Đế cao su'),
('DE02', N'Đế EVA'),
('DE03', N'Đế PU');

-- ThuongHieu
INSERT INTO ThuongHieu VALUES
('TH01', N'Nike'),
('TH02', N'Adidas'),
('TH03', N'Puma');

-- Size
INSERT INTO Size VALUES
('S36', '36'),
('S37', '37'),
('S38', '38'),
('S39', '39');

-- MauSac
INSERT INTO MauSac VALUES
('MS01', N'Đen'),
('MS02', N'Trắng'),
('MS03', N'Xanh dương');

-- KieuDang
INSERT INTO KieuDang VALUES
('KD01', N'Thể thao'),
('KD02', N'Casual'),
('KD03', N'Sneaker');

-- XuatXu
INSERT INTO XuatXu VALUES
('XX01', N'Việt Nam'),
('XX02', N'Mỹ'),
('XX03', N'Trung Quốc');

-- KhachHang
INSERT INTO KHACHANG VALUES
('KH00', 'Khách lẻ', 1, '0000000000', 'khachle001@example.com', 1),
('KH01', N'Nguyễn Văn A', 1, '0905123456', 'vana@gmail.com', 1),
('KH02', N'Trần Thị B', 0, '0906234567', 'thib@gmail.com', 1);


-- GiamGia
INSERT INTO GiamGia (MaGiamGia, NgayBatDau, NgayHetHan, LoaiGiam, MucGiamToiDa, GiaTri, DieuKien, TrangThai)
VALUES 
-- Giảm 10% đơn từ 500k, tối đa 100k
('GG01', '2025-08-01', '2025-08-10', N'%', 100000.00, 10.00, 500000.00, 1),

-- Giảm 50k cho đơn từ 700k
('GG02', '2025-08-05', '2025-08-20', N'Tiền', NULL, 50000.00, 700000.00, 1),

-- Giảm 20% cho đơn từ 1 triệu, tối đa 150k
('GG03', '2025-08-10', '2025-08-25', N'%', 150000.00, 20.00, 1000000.00, 1),

-- Giảm 30k cho đơn từ 300k
('GG04', '2025-08-01', '2025-08-31', N'Tiền', NULL, 30000.00, 300000.00, 1),

-- Giảm 15% đơn từ 1.5 triệu, tối đa 200k
('GG05', '2025-09-01', '2025-09-05', N'%', 200000.00, 15.00, 1500000.00, 1),

-- Mã cũ, hết hạn
('GG06', '2025-07-01', '2025-07-15', N'Tiền', NULL, 40000.00, 600000.00, 0);

-- NhanVien
INSERT INTO NHANVIEN VALUES
('NV01', N'Lê Văn C', 1, '1995-01-01', '0907345678', 'levanc@gmail.com', 1, N'Quản lý', NULL),
('NV02', N'Phạm Thị D', 0, '1998-05-10', '0908456789', 'thid@gmail.com', 1, N'Nhân viên', 'NV01');

-- TaiKhoan
INSERT INTO TAIKHOAN VALUES
('TK01', 'QuanLy', 'quanly123', 1, 'NV01'),
('TK02', 'NhanVien', 'nhanvien123', 1, 'NV02');

-- SanPham
INSERT INTO SanPham VALUES
('SP0001', N'Giày thể thao nam Nike', 1200000, N'Giày chất liệu cao cấp, đế cao su bền.', 'DE01', 'XX02', 'TH01', 'KD01'),
('SP0002', N'Giày sneaker nữ Adidas', 950000, N'Phong cách năng động, hợp thời trang.', 'DE02', 'XX03', 'TH02', 'KD03');

-- SanPhamChiTiet
INSERT INTO SanPhamChiTiet VALUES
('SPCT0001', 'SP0001', 1, 10, 'MS01', 'S38'),
('SPCT0002', 'SP0001', 1, 5, 'MS02', 'S39'),
('SPCT0003', 'SP0002', 1, 8, 'MS03', 'S37');

-- HoaDon
INSERT INTO HOADON VALUES
('HD01', '2025-08-01', 2400000, 200000, 2200000, 1,'GG01', 'NV02', 'KH01'),
('HD02', '2025-08-02', 950000, 0, 950000, 1, NULL, 'NV02', 'KH02');

-- HoaDonChiTiet
INSERT INTO HOADONCHITIET VALUES
('HDCT01', 1200000, 2, 'HD01', 'SPCT0001'),
('HDCT02', 950000, 1, 'HD02', 'SPCT0003');