package org.ericlps.pocketwallet.repositories;

import org.ericlps.pocketwallet.entity.Conta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ContaRepository extends JpaRepository<Conta, UUID> {

    Optional<Conta> findByNumeroConta(Integer numeroConta);

}
