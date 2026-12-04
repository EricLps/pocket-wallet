package org.ericlps.pocketwallet.dto;

import org.ericlps.pocketwallet.entity.Usuario;

import java.math.BigDecimal;

public record ContaResponse(Integer numeroConta,
                            Usuario usuario,
                            BigDecimal saldo) {
}
