package org.ericlps.pocketwallet.mapper;

import org.ericlps.pocketwallet.dto.UsuarioResponse;
import org.ericlps.pocketwallet.entity.Usuario;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class UsuarioMapperTest {

    private final UsuarioMapper mapper = new UsuarioMapper();

    @Test
    void deveMascararCpfNaResposta() {
        // given
        Usuario usuario = new Usuario("Maria Teste", "529.982.247-25", "Maria@Teste.com", "hash-falso");

        // when
        UsuarioResponse response = mapper.toResponse(usuario);

        // then
        assertThat(response.cpfMascarado()).isEqualTo("***.982.247-**");
    }

    @Test
    void deveCopiarNomeEEmailParaResposta() {
        // given
        Usuario usuario = new Usuario("Maria Teste", "529.982.247-25", "Maria@Teste.com", "hash-falso");

        // when
        UsuarioResponse response = mapper.toResponse(usuario);

        // then
        assertThat(response.nome()).isEqualTo("Maria Teste");
        assertThat(response.email()).isEqualTo("maria@teste.com");
    }
}