// BinService.java
package com.ecosmart.ecosmart_bin.service;

import com.ecosmart.ecosmart_bin.dto.BinRequest;
import com.ecosmart.ecosmart_bin.dto.PlasticTypeDTO;
import com.ecosmart.ecosmart_bin.entity.Bin;
import com.ecosmart.ecosmart_bin.entity.PlasticType;
import com.ecosmart.ecosmart_bin.repository.BinRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Arrays;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BinService {

    private final BinRepository binRepository;

    /**
     * Créer une nouvelle borne avec un type de plastique spécifique
     */
    public Bin creerBorne(BinRequest request) {
        Bin bin = new Bin();
        bin.setNom(request.getNom());
        bin.setLocalisation(request.getLocalisation());
        bin.setEtat("VIDE");
        bin.setNiveauRemplissage(0);
        bin.setLatitude(request.getLatitude());
        bin.setLongitude(request.getLongitude());
        return binRepository.save(bin);
    }

    /**
     * Créer une borne directement avec l'entité (ancienne méthode, conservée pour compatibilité)
     */
    public Bin creerBorne(Bin bin) {
        bin.setEtat("VIDE");
        bin.setNiveauRemplissage(0);
        return binRepository.save(bin);
    }

    public List<Bin> toutes() {
        return binRepository.findAll();
    }

    public Bin getById(Long id) {
        return binRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Borne introuvable : " + id));
    }

    public Bin mettreAJourNiveau(Long id, double niveau) {
        Bin bin = getById(id);
        bin.setNiveauRemplissage(niveau);
        bin.setEtat(niveau >= 90 ? "PLEIN" : niveau >= 50 ? "PARTIEL" : "VIDE");
        return binRepository.save(bin);
    }

    public List<Bin> getBornesPlein() {
        return binRepository.findByEtat("PLEIN");
    }

    /**
     * Retourner les bornes par type de matière
     * Cette méthode n'est plus pertinente car une borne n'a plus de type de plastique.
     */
    // public List<Bin> getBornesByType(PlasticType type) {
    //     return new ArrayList<>(); // ou null, ou throw new UnsupportedOperationException()
    // }

    public void supprimerBorne(Long id) {
        binRepository.deleteById(id);
    }

    /**
     * Récupérer la liste de tous les types de plastiques disponibles
     */
    public List<PlasticTypeDTO> getTousLesTypes() {
        return Arrays.stream(PlasticType.values())
                .map(PlasticTypeDTO::from)
                .collect(Collectors.toList());
    }
}