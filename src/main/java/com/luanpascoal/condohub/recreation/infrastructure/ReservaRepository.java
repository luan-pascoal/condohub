package com.luanpascoal.condohub.recreation.infrastructure;

import com.luanpascoal.condohub.recreation.domain.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.UUID;

@Repository
public interface ReservaRepository extends JpaRepository<Reserva, UUID> {

    // O Spring lê esse nome gigante e já cria o "SELECT" no banco sozinho!
    boolean existsByAreaComumIdAndDataReserva(UUID areaComumId, LocalDate dataReserva);
}