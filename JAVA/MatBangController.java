package com.example.tcomplex.controller;

import com.example.tcomplex.entity.MatBang;
import com.example.tcomplex.repository.MatBangRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.temporal.ChronoUnit;
import java.util.List;

@Controller
@RequestMapping("/mat-bang")
public class MatBangController {

    @Autowired
    private MatBangRepository repository;

    // YÊU CẦU 2 & TÌM KIẾM: Hiển thị danh sách
    @GetMapping
    public String list(Model model, 
                       @RequestParam(required = false) String loaiMatBang,
                       @RequestParam(required = false) Integer tang,
                       @RequestParam(required = false) Double giaChoThue) {
        List<MatBang> list;
        if (loaiMatBang != null || tang != null || giaChoThue != null) {
            // Xử lý chuỗi rỗng từ form thành null
            if (loaiMatBang != null && loaiMatBang.isEmpty()) loaiMatBang = null;
            list = repository.searchMatBang(loaiMatBang, tang, giaChoThue);
        } else {
            list = repository.findAllByOrderByDienTichAsc();
        }
        model.addAttribute("matBangs", list);
        return "list";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("matBang", new MatBang());
        return "create";
    }


    @PostMapping("/create")
    public String save(@ModelAttribute MatBang matBang, Model model, RedirectAttributes redirectAttributes) {
        boolean hasError = false;

        // 1. Validate: Trùng mã mặt bằng
        if (repository.existsById(matBang.getMaMatBang())) {
            model.addAttribute("errorMaMB", "Mã mặt bằng vừa thêm đã tồn tại");
            hasError = true;
        }

        if (matBang.getNgayBatDau() != null && matBang.getNgayKetThuc() != null) {
            long monthsBetween = ChronoUnit.MONTHS.between(matBang.getNgayBatDau(), matBang.getNgayKetThuc());
            if (monthsBetween < 6) {
                model.addAttribute("errorDate", "Ngày bắt đầu phải nhỏ hơn ngày kết thúc ít nhất là 6 tháng");
                hasError = true;
            }
        }

        if (hasError) {
            return "create"; 
        }

        repository.save(matBang);
        redirectAttributes.addFlashAttribute("message", "Thêm mới mặt bằng thành công!");
        return "redirect:/mat-bang";
    }


    @PostMapping("/delete")
    public String delete(@RequestParam String maMatBang, RedirectAttributes redirectAttributes) {
        if (repository.existsById(maMatBang)) {
            repository.deleteById(maMatBang);
            redirectAttributes.addFlashAttribute("message", "Xóa mặt bằng thành công!");
        }
        return "redirect:/mat-bang";
    }
}