package com.example.qlpt.controller;

import com.example.qlpt.dto.boardinghouse.BoardingHouseRequest;
import com.example.qlpt.dto.boardinghouse.BoardingHouseResponse;
import com.example.qlpt.service.BoardingHouseService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/boarding-house")
public class BoardingHouseController {
    private final BoardingHouseService boardingHouseService;
    public BoardingHouseController(BoardingHouseService boardingHouseService) {
        this.boardingHouseService = boardingHouseService;
    }
    @PostMapping
    public ResponseEntity<BoardingHouseResponse> create(
            @RequestBody BoardingHouseRequest request,
            Authentication authentication) {
        String email = authentication.getName();
        return ResponseEntity.ok(boardingHouseService.create(request, email));
    }
    @GetMapping
    public ResponseEntity<List<BoardingHouseResponse>> getAll(Authentication authentication){
        String email = authentication.getName();
        return ResponseEntity.ok(boardingHouseService.getAll(email));
    }
    @PutMapping("/{id}")
    public ResponseEntity<BoardingHouseResponse> update(
            @PathVariable Long id,
            @RequestBody BoardingHouseRequest request,
            Authentication authentication) {
        String email = authentication.getName();
        return ResponseEntity.ok(boardingHouseService.update(id,request, email));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id,
            Authentication authentication) {
        String email = authentication.getName();
        boardingHouseService.delete(id, email);
        return ResponseEntity.noContent().build();
    }
}
