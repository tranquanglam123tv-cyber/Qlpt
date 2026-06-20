package com.example.qlpt.service;

import com.example.qlpt.dto.boardinghouse.BoardingHouseRequest;
import com.example.qlpt.dto.boardinghouse.BoardingHouseResponse;
import com.example.qlpt.entity.boardinghouse.BoardingHouse;
import com.example.qlpt.entity.user.User;
import com.example.qlpt.reponsitory.BoardingHouseReponsity;
import com.example.qlpt.reponsitory.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BoardingHouseService {
    private final BoardingHouseReponsity boardingHouseReponsity;
    private final UserRepository userRepository;

    public BoardingHouseService(BoardingHouseReponsity boardingHouseReponsity,
                                UserRepository userRepository) {
        this.boardingHouseReponsity = boardingHouseReponsity;
        this.userRepository = userRepository;
    }

    public BoardingHouseResponse create(BoardingHouseRequest request, String email) {
        User owner = userRepository.findByEmail(email);
        if (owner == null) {
            throw new RuntimeException("User not found");
        }
        BoardingHouse boardingHouse = new BoardingHouse();
        boardingHouse.setOwner(owner);
        boardingHouse.setName(request.getName());
        boardingHouse.setAddress(request.getAddress());
        boardingHouse.setDescription(request.getDescription());
        BoardingHouse saved = boardingHouseReponsity.save(boardingHouse);
        return toResponse(saved);
    }

    public List<BoardingHouseResponse> getAll(String email) {
        User owner = userRepository.findByEmail(email);
        if (owner == null) {
            throw new RuntimeException("User not found");
        }
        return boardingHouseReponsity.findByOwnerId(owner.getId())
                .stream()
                .map(this::toResponse)
                .toList();
    }
    public BoardingHouseResponse update (Long id, BoardingHouseRequest request, String email) {
        User owner = userRepository.findByEmail(email);
        if (owner == null) {
            throw new RuntimeException("User not found");
        }
        BoardingHouse boardingHouse = boardingHouseReponsity
                .findByIdAndOwnerId(id, owner.getId())
                .orElseThrow(() -> new RuntimeException("Boarding house not found"));
        boardingHouse.setName(request.getName());
        boardingHouse.setAddress(request.getAddress());
        boardingHouse.setDescription(request.getDescription());
        BoardingHouse saved = boardingHouseReponsity.save(boardingHouse);
        return toResponse(saved);
    }
    public void delete(Long id, String email){
        User owner = userRepository.findByEmail(email);
        if (owner == null) {
            throw new RuntimeException("User not found");
        }
        BoardingHouse boardingHouse = boardingHouseReponsity
                .findByIdAndOwnerId(id, owner.getId())
                .orElseThrow(() -> new RuntimeException("Boarding house not found"));
        boardingHouseReponsity.delete(boardingHouse);
    }
    private BoardingHouseResponse toResponse (BoardingHouse boardingHouse) {
        return new BoardingHouseResponse(
                boardingHouse.getId(),
                boardingHouse.getName(),
                boardingHouse.getAddress(),
                boardingHouse.getDescription(),
                boardingHouse.getOwner().getId(),
                boardingHouse.getOwner().getFullName()
        );
    }
}
