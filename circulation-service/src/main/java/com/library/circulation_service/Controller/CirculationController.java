package com.library.circulation_service.controller;

import com.library.circulation_service.dto.CirculationDTO;
import com.library.circulation_service.entity.Circulation;
import com.library.circulation_service.repository.CirculationRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@RestController
@RequestMapping("/circulations")
public class CirculationController {

    private final RestTemplate restTemplate;
    private final CirculationRepository repository;

    public CirculationController(RestTemplate restTemplate,
                                 CirculationRepository repository) {
        this.restTemplate = restTemplate;
        this.repository = repository;
    }

    /* =========================
      جلب كتاب عبر API Gateway
       ========================= */
    @GetMapping("/book/{id}")
    @CircuitBreaker(name = "bookService", fallbackMethod = "fallback")
    public ResponseEntity<?> getBook(@PathVariable Long id) {
        try {
            String book = restTemplate.getForObject(
                    "http://api-gateway/books/" + id,
                    String.class
            );
            return ResponseEntity.ok(book);

        } catch (HttpClientErrorException.NotFound e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(" Book with ID " + id + " not found");

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(" Failed to fetch book with id = " + id);
        }
    }

    /* =========================
       إنشاء عملية إعارة
       ========================= */
    @PostMapping
    public ResponseEntity<?> save(@RequestBody CirculationDTO dto) {
        try {
            if (dto.getBook_id() == null) {
                return ResponseEntity.badRequest()
                        .body(" bookId cannot be null");
            }

            Boolean exists = restTemplate.getForObject(
                    "http://api-gateway/books/" + dto.getBook_id() + "/exists",
                    Boolean.class
            );

            if (exists == null || !exists) {
                return ResponseEntity.badRequest()
                        .body(" Book ID does not exist");
            }

            Circulation c = new Circulation();
            c.setBorrower_name(dto.getBorrower_name());
            c.setBook_id(dto.getBook_id());

            Circulation saved = repository.save(c);

            CirculationDTO response = new CirculationDTO(
                    saved.getId(),
                    saved.getBorrower_name(),
                    saved.getBook_id()
            );

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(" Error while saving circulation");
        }
    }

    /* =========================
      ⃣جلب إعارة حس ID
       ========================= */
    @GetMapping("/id/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        try {
            Circulation c = repository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Not Found"));

            CirculationDTO dto = new CirculationDTO(
                    c.getId(),
                    c.getBorrower_name(),
                    c.getBook_id()
            );

            return ResponseEntity.ok(dto);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(" Circulation not found with id = " + id);
        }
    }

    /* =========================
      جلب جميع الإعارات
       ========================= */
    @GetMapping
    public ResponseEntity<?> getAll() {
        try {
            List<CirculationDTO> list = repository.findAll()
                    .stream()
                    .map(c -> new CirculationDTO(
                            c.getId(),
                            c.getBorrower_name(),
                            c.getBook_id()))
                    .toList();

            return ResponseEntity.ok(list);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(" Failed to fetch circulations");
        }
    }

    /* =========================
       حذف إعارة
       ========================= */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            if (!repository.existsById(id)) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(" Circulation not found with id = " + id);
            }

            repository.deleteById(id);
            return ResponseEntity.ok(" Circulation deleted successfully");

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(" Error while deleting circulation");
        }
    }

    /* ====== ===================
       fallback (CircuitBreaker)
       ========================= */
    public ResponseEntity<?> fallback(Long id, Throwable ex) {
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                .body(" Catalog Book Service is DOWN");
    }
}
