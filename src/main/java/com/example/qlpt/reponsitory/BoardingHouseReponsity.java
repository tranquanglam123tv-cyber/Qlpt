package com.example.qlpt.reponsitory;

import com.example.qlpt.entity.boardinghouse.BoardingHouse;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BoardingHouseReponsity extends JpaRepository<BoardingHouse, Long> {
    List<BoardingHouse> findByOwnerId(Long ownerId);
    Optional<BoardingHouse> findByIdAndOwnerId (Long id, Long ownerId);

}
