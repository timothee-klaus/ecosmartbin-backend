package com.ecosmart.ecosmart_bin.service;

import com.ecosmart.ecosmart_bin.dto.StatsDTO;
import com.ecosmart.ecosmart_bin.dto.DepositRequest;
import com.ecosmart.ecosmart_bin.entity.Bin;
import com.ecosmart.ecosmart_bin.entity.Deposit;
import com.ecosmart.ecosmart_bin.entity.User;
import com.ecosmart.ecosmart_bin.repository.BinRepository;
import com.ecosmart.ecosmart_bin.repository.DepositRepository;
import com.ecosmart.ecosmart_bin.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DepositService {
    private final DepositRepository depositRepository;
    private final UserRepository userRepository;
    private final BinRepository binRepository;
    private final UserService userService;
    private final com.ecosmart.ecosmart_bin.service.PlasticPointService plasticPointService;


    public StatsDTO getStatsForUser(Long userId) {
        StatsDTO stats = new StatsDTO();
        var depots = depositRepository.findByUserId(userId);
        stats.setTotalDepots(depots.size());
        double totalKg = depots.stream().mapToDouble(Deposit::getPoids).sum();
        stats.setTotalKg(totalKg);
        // Supposons 1kg = 1.7kg CO2 évité (exemple)
        stats.setTotalCo2Evite(Math.round(totalKg * 1.7 * 10.0) / 10.0);
        int pointsTotaux = depots.stream().mapToInt(Deposit::getPointsGagnes).sum();
        stats.setPointsTotaux(pointsTotaux);
        return stats;
    }

    public Deposit enregistrerDepot(DepositRequest request) {
        User user = userRepository.findByNumeroCarte(request.getNumeroCarte())
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable avec ce numéro de carte"));

        Bin bin = binRepository.findById(request.getBinId())
                .orElseThrow(() -> new RuntimeException("Borne introuvable"));

        if ("PLEIN".equals(bin.getEtat())) {
            throw new RuntimeException("La borne est pleine");
        }

        com.ecosmart.ecosmart_bin.entity.PlasticType typeUtilise = request.getTypePlastique();
        double poidsKg = request.getPoids() / 1000.0;
        int pointsGagnes = (typeUtilise != null) ? typeUtilise.getPoints() : 0;

        Deposit deposit = Deposit.builder()
                .user(user)
                .bin(bin)
                .poids(request.getPoids())
                .pointsGagnes(pointsGagnes)
                .typePlastique(typeUtilise)
                .dateDepot(LocalDateTime.now())
                .build();

        depositRepository.save(deposit);
        // Ajout des points à l'utilisateur
        user.setPoints(user.getPoints() + pointsGagnes);
        userRepository.save(user);
        // Mise à jour du niveau de la borne
        bin.setNiveauRemplissage(bin.getNiveauRemplissage() + poidsKg * 100); // exemple
        binRepository.save(bin);
        return deposit;
    }

    public List<Deposit> getHistoriqueByUser(Long userId) {
        return depositRepository.findByUserId(userId);
    }

    public List<Deposit> getAllDeposits() {
        return depositRepository.findAll();
    }

    public Double getTotalPoidsCollecte() {
        Double total = depositRepository.totalPoidsCollecte();
        return total != null ? total : 0.0;
    }
}