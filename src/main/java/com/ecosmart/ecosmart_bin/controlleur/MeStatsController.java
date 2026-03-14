package com.ecosmart.ecosmart_bin.controlleur;

import com.ecosmart.ecosmart_bin.dto.StatsDTO;
import com.ecosmart.ecosmart_bin.entity.User;
import com.ecosmart.ecosmart_bin.service.DepositService;
import com.ecosmart.ecosmart_bin.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users/me/stats")
@RequiredArgsConstructor
@Tag(name = "Utilisateur", description = "Stats utilisateur connecté")
public class MeStatsController {

    private final DepositService depositService;
    private final UserService userService;

    @GetMapping
    @Operation(summary = "Stats de recyclage de l'utilisateur connecté")
    public ResponseEntity<StatsDTO> getStats(@RequestHeader(value = "X-USER-ID", required = false) Long userId) {
        if (userId == null) {
            return ResponseEntity.status(401).build();
        }
        try {
            User user = userService.getById(userId);
            StatsDTO stats = depositService.getStatsForUser(user.getId());
            return ResponseEntity.ok(stats);
        } catch (Exception e) {
            return ResponseEntity.status(401).build();
        }
    }
}

