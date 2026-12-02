package org.ericlps.pocketwallet.repositories;

import org.ericlps.pocketwallet.entity.ChavePix;
import org.ericlps.pocketwallet.entity.Conta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ChavePixRepository extends JpaRepository<ChavePix, UUID> {

    boolean existsByChave(String chave);

    Optional<ChavePix> findByChave(String chave);

    List<ChavePix> findChavesByContaId(UUID contaID);

}
