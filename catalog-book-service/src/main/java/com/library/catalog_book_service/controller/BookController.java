package com.library.catalog_book_service.controller;

import com.library.catalog_book_service.dto.BookDTO;
import com.library.catalog_book_service.entity.Book;
import com.library.catalog_book_service.repository.BookRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookRepository repo;
    private final RestTemplate restTemplate;

    public BookController(BookRepository repo, RestTemplate restTemplate) {
        this.repo = repo;
        this.restTemplate = restTemplate;
    }

    // =========================
    // جلب كتاب حسب ID
    // =========================
    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable Long id) {
        try {
            Book book = repo.findById(id)
                    .orElseThrow(() -> new RuntimeException("Book not found"));

            BookDTO dto = new BookDTO(
                    book.getId(),
                    book.getName(),
                    book.getAuthor(),
                    book.getDeptId()
            );

            return ResponseEntity.ok(dto);

        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Book with ID " + id + " not found");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while fetching book");
        }
    }

    // =========================
    // التحقق من وجود كتاب
    // =========================
    @GetMapping("/{id}/exists")
    public ResponseEntity<?> exists(@PathVariable Long id) {
        try {
            boolean exists = repo.existsById(id);
            return ResponseEntity.ok(exists);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while checking book existence");
        }
    }

    // =========================
    // جلب جميع الكتب
    // =========================
    @GetMapping
    public ResponseEntity<?> getAll() {
        try {
            List<BookDTO> list = repo.findAll()
                    .stream()
                    .map(book -> new BookDTO(
                            book.getId(),
                            book.getName(),
                            book.getAuthor(),
                            book.getDeptId()
                    ))
                    .toList();

            return ResponseEntity.ok(list);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while fetching books list");
        }
    }

    // =========================
    // إنشاء كتاب جديد
    // =========================
    @PostMapping
    public ResponseEntity<?> save(@RequestBody BookDTO dto) {
        try {
            if (dto.getName() == null || dto.getAuthor() == null || dto.getDeptId() == null) {
                return ResponseEntity.badRequest()
                        .body("Name, Author and Department ID are required");
            }

            Boolean exists = restTemplate.getForObject(
                    "http://api-gateway/departments/"
                            + dto.getDeptId() + "/exists",
                    Boolean.class
            );

            if (exists == null || !exists) {
                return ResponseEntity.badRequest()
                        .body("Department ID does not exist");
            }

            Book book = new Book();
            book.setName(dto.getName());
            book.setAuthor(dto.getAuthor());
            book.setDeptId(dto.getDeptId());

            Book saved = repo.save(book);

            BookDTO response = new BookDTO(
                    saved.getId(),
                    saved.getName(),
                    saved.getAuthor(),
                    saved.getDeptId()
            );

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body("Book created successfully: " + response);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while creating book");
        }
    }

    // =========================
    // تحديث كتاب
    // =========================
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id,
                                    @RequestBody BookDTO dto) {
        try {
            Book book = repo.findById(id)
                    .orElseThrow(() -> new RuntimeException("Book not found"));

            book.setName(dto.getName());
            book.setAuthor(dto.getAuthor());
            book.setDeptId(dto.getDeptId());

            Book updated = repo.save(book);

            BookDTO response = new BookDTO(
                    updated.getId(),
                    updated.getName(),
                    updated.getAuthor(),
                    updated.getDeptId()
            );

            return ResponseEntity.ok("Book updated successfully: " + response);

        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Book with ID " + id + " not found");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while updating book");
        }
    }

    // =========================
    // حذف كتاب
    // =========================
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            if (!repo.existsById(id)) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Book with ID " + id + " does not exist");
            }

            repo.deleteById(id);
            return ResponseEntity.ok("Book deleted successfully");

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while deleting book");
        }
    }
}
