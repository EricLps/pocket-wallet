package org.ericlps.pocketwallet.mapper;

import org.ericlps.pocketwallet.dto.UsuarioResponse;
import org.ericlps.pocketwallet.entity.Usuario;
import org.springframework.stereotype.Component;

@Component
public class UsuarioMapper {

    public UsuarioResponse toResponse(Usuario usuario){

        return new UsuarioResponse(
                usuario.getId(),
                usuario.getNome(),
                mascararCpf(usuario.getCpf()),
                usuario.getEmail(),
                usuario.getCriadoEm()
        );

    }

    private String mascararCpf(String cpf){

        String bloco1 = cpf.substring(3,6);
        String bloco2 = cpf.substring(6,9);

        return "***.%s.%s-**".formatted(bloco1, bloco2);

    }

}
