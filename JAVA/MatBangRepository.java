package com.example.tcomplex.repository;

import com.example.tcomplex.entity.MatBang;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface MatBangRepository extends JpaRepository<MatBang, String> {
    

    List<MatBang> findAllByOrderByDienTichAsc();


    @Query("SELECT m FROM MatBang m WHERE " +
           "(:loaiMatBang IS NULL OR m.loaiMatBang = :loaiMatBang) AND " +
           "(:tang IS NULL OR m.tang = :tang) AND " +
           "(:giaChoThue IS NULL OR m.giaChoThue <= :giaChoThue) " +
           "ORDER BY m.dienTich ASC")
    List<MatBang> searchMatBang(@Param("loaiMatBang") String loaiMatBang, 
                                @Param("tang") Integer tang, 
                                @Param("giaChoThue") Double giaChoThue);
}