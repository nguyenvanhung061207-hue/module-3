DROP TABLE IF EXISTS mat_bang;

USE tcomplex_db;

CREATE TABLE mat_bang (
    ma_mat_bang VARCHAR(20) PRIMARY KEY,
    dien_tich DOUBLE NOT NULL,
    trang_thai VARCHAR(50) NOT NULL,
    tang INT NOT NULL,
    loai_mat_bang VARCHAR(50) NOT NULL,
    mo_ta VARCHAR(255),
    gia_cho_thue DOUBLE NOT NULL,
    ngay_bat_dau DATE NOT NULL,
    ngay_ket_thuc DATE NOT NULL
)