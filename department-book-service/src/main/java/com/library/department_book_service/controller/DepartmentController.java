package com.library.department_book_service.controller;

import com.library.department_book_service.dto.DepartmentDTO;
import com.library.department_book_service.entity.Department;
import com.library.department_book_service.repository.DepartmentRepository;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/departments")
public class DepartmentController {

    private final DepartmentRepository repository;

    public DepartmentController(DepartmentRepository repository) {
        this.repository = repository;
    }
      // رابط لفتح لوحة تحكم الأقسام
    // داخل الـ Controller الخاص بك


    // =========================
    // التحقق من وجود قسم
    // =========================
    @GetMapping("/{id}/exists")
    public ResponseEntity<?> exists(@PathVariable Long id) {
        try {
            boolean exists = repository.existsById(id);
            return ResponseEntity.ok(exists);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while checking department existence");
        }
    }

    // =========================
    // جلب قسم محدد
    // =========================
    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable Long id) {
        try {
            Department d = repository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Department not found"));

            DepartmentDTO dto = new DepartmentDTO(d.getId(), d.getName());
            return ResponseEntity.ok(dto);

        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Department with ID " + id + " not found");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while fetching department");
        }
    }

    // =========================
    // جلب جميع الأقسام
    // =========================
    @GetMapping
    public ResponseEntity<?> getAll() {
        try {
            List<DepartmentDTO> list = repository.findAll()
                    .stream()
                    .map(d -> new DepartmentDTO(d.getId(), d.getName()))
                    .toList();

            return ResponseEntity.ok(list);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while fetching departments list");
        }
    }

    // =========================
    // إنشاء قسم جديد
    // =========================
    @PostMapping
    public ResponseEntity<?> save(@RequestBody DepartmentDTO dto) {
        try {
            if (dto.getName() == null || dto.getName().isBlank()) {
                return ResponseEntity.badRequest()
                        .body("Department name cannot be empty");
            }

            Department d = new Department();
            d.setName(dto.getName());

            Department saved = repository.save(d);

            DepartmentDTO response =
                    new DepartmentDTO(saved.getId(), saved.getName());

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body("Department created successfully: " + response);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while creating department");
        }
    }

    // =========================
    // تحديث قسم موجود
    // =========================
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id,
                                    @RequestBody DepartmentDTO dto) {
        try {
            Department d = repository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Department not found"));

            d.setName(dto.getName());
            Department updated = repository.save(d);

            DepartmentDTO response =
                    new DepartmentDTO(updated.getId(), updated.getName());

            return ResponseEntity.ok("Department updated successfully: " + response);

        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Department with ID " + id + " not found");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while updating department");
        }
    }

    // =========================
    // حذف قسم
    // =========================
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            if (!repository.existsById(id)) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Department with ID " + id + " does not exist");
            }

            repository.deleteById(id);
            return ResponseEntity.ok("Department deleted successfully");

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while deleting department");
        }
    }
}
