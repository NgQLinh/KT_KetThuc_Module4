-- ============================================
-- XÓA DATABASE NẾU ĐÃ TỒN TẠI
-- ============================================
DROP DATABASE IF EXISTS cinema_promotion_db;

-- ============================================
-- TẠO DATABASE QUẢN LÝ KHUYẾN MÃI RẠP CHIẾU PHIM
-- ============================================
CREATE DATABASE cinema_promotion_db;

USE cinema_promotion_db;

-- ============================================
-- XÓA BẢNG promotions NẾU TỒN TẠI
-- ============================================
DROP TABLE IF EXISTS promotions;

-- ============================================
-- TẠO BẢNG promotions
-- ============================================
CREATE TABLE promotions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    
    -- Tiêu đề chương trình khuyến mãi
    title VARCHAR(255) NOT NULL,
    
    -- Thời gian bắt đầu
    start_date DATE NOT NULL,
    
    -- Thời gian kết thúc
    end_date DATE NOT NULL,
    
    -- Loại khuyến mãi: 'AMOUNT' (số tiền) hoặc 'PERCENT' (phần trăm)
    discount_type VARCHAR(10) NOT NULL DEFAULT 'AMOUNT',
    
    -- Mức giảm giá theo số tiền (> 10.000 VND)
    discount_amount DECIMAL(15,2) NULL,
    
    -- Mức giảm giá theo phần trăm (1-100)
    discount_percent DECIMAL(5,2) NULL,
    
    -- Chi tiết chương trình khuyến mãi
    details TEXT,
    
    -- Thời điểm tạo bản ghi
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    
    -- Ràng buộc ngày kết thúc > ngày bắt đầu
    CHECK (end_date > start_date),
    
    -- Ràng buộc: nếu là AMOUNT thì discount_amount > 10000, nếu là PERCENT thì discount_percent > 0 và <= 100
    CHECK (
        (discount_type = 'AMOUNT' AND discount_amount > 10000 AND discount_percent IS NULL) OR
        (discount_type = 'PERCENT' AND discount_percent > 0 AND discount_percent <= 100 AND discount_amount IS NULL)
    )
);

-- ============================================
-- DỮ LIỆU MẪU (phù hợp để test CRUD)
-- ============================================
INSERT INTO promotions (title, start_date, end_date, discount_type, discount_amount, discount_percent, details)
VALUES
    ('Khuyến mãi hè siêu hot', '2025-06-10', '2025-06-20', 'AMOUNT', 20000, NULL, 'Giảm ngay 20.000 VNĐ cho các suất chiếu phim 2D.'),
    ('Ưu đãi cuối tuần', '2025-07-01', '2025-07-05', 'PERCENT', NULL, 15.00, 'Giảm 15% cho tất cả vé xem phim cuối tuần.'),
    ('Giảm giá thành viên mới', '2025-08-01', '2025-08-15', 'AMOUNT', 50000, NULL, 'Tặng ưu đãi đặc biệt cho thành viên mới đăng ký.');