package org.ericlps.pocketwallet.dto;

import java.time.Instant;
import java.util.UUID;

public record UsuarioResponse(UUID id,
                              String nome,
                              String cpfMascarado,
                              String email,
                              Instant criadoEm) {

}
