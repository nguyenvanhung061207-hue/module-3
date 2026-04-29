package com.example.tcomplex.entity;

import org.springframework.format.annotation.DateTimeFormat;
import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "mat_bang")
public class MatBang {
    @Id
    @Column(name = "ma_mat_bang")
    private String maMatBang;
    
    private Double dienTich;
    private String trangThai;
    private Integer tang;
    private String loaiMatBang;
    private String moTa;
    private Double giaChoThue;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate ngayBatDau;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate ngayKetThuc;

    // Getters and Setters (Tạo tự động hoặc dùng @Data của Lombok)
}