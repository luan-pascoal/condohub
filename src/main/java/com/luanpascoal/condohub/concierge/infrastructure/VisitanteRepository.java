package com.luanpascoal.condohub.concierge.infrastructure;

import com.luanpascoal.condohub.concierge.domain.Visitante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface VisitanteRepository extends JpaRepository<Visitante, UUID> {
}