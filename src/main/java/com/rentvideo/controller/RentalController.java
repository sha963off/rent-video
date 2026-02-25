package com.rentvideo.controller;

import com.rentvideo.controller.dto.RentalDTO;
import com.rentvideo.model.entity.Rental;
import com.rentvideo.service.RentalService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/rentals")
public class RentalController {
    private final RentalService rentalService;

    public RentalController(RentalService rentalService) {
        this.rentalService = rentalService;
    }

    private RentalDTO toDto(Rental r) {
        RentalDTO dto = new RentalDTO();
        dto.setId(r.getId());
        dto.setVideoId(r.getVideo().getId());
        dto.setVideoTitle(r.getVideo().getTitle());
        dto.setRentedAt(r.getRentedAt());
        dto.setReturnedAt(r.getReturnedAt());
        dto.setActive(r.isActive());
        return dto;
    }

    /**
     * Returns the rental history for the authenticated user. Admins can supply a userEmail query
     * parameter to view another user’s history.
     */
    @GetMapping
    public List<RentalDTO> getHistory(@RequestParam(required = false) String userEmail,
                                      Authentication authentication) {
        String email = (userEmail != null && authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN")))
                ? userEmail
                : authentication.getName();
        return rentalService.getAllRentals(email).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @GetMapping("/active")
    public List<RentalDTO> getActive(@RequestParam(required = false) String userEmail,
                                     Authentication authentication) {
        String email = (userEmail != null && authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN")))
                ? userEmail
                : authentication.getName();
        return rentalService.getActiveRentals(email).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }
}
