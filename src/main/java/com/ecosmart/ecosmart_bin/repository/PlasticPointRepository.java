package com.ecosmart.ecosmart_bin.repository;

import com.ecosmart.ecosmart_bin.entity.PlasticPoint;
import com.ecosmart.ecosmart_bin.entity.PlasticType;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface PlasticPointRepository extends JpaRepository<PlasticPoint, Long> {
    Optional<PlasticPoint> findByType(PlasticType type);
}

