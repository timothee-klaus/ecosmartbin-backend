package com.ecosmart.ecosmart_bin.service;

import com.ecosmart.ecosmart_bin.entity.PlasticPoint;
import com.ecosmart.ecosmart_bin.entity.PlasticType;
import com.ecosmart.ecosmart_bin.repository.PlasticPointRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PlasticPointService {
    private final PlasticPointRepository plasticPointRepository;

    public int getPointsForType(PlasticType type) {
        Optional<PlasticPoint> point = plasticPointRepository.findByType(type);
        return point.map(PlasticPoint::getPointsParKg).orElse(0);
    }
}

