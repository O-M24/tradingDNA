package com.tradingpsy.backend.repository;

import com.tradingpsy.backend.model.Archetype;
import com.tradingpsy.backend.model.ColorType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ArchetypeRepository extends JpaRepository<Archetype, Long> {
    Optional<Archetype> findByPrimaryColorAndSecondaryColor(ColorType primaryColor, ColorType secondaryColor);
}
