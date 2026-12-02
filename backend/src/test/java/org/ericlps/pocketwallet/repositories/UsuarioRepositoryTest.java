package org.ericlps.pocketwallet.repositories;

import org.ericlps.pocketwallet.entity.Usuario;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class UsuarioRepositoryTest {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @BeforeEach
    void setUp(){

        Usuario usuario = new Usuario("Maria Teste", "529.982.247-25", "Maria@Teste.com", "hash-falso");
        usuarioRepository.save(usuario);

    }

    @Test
    void deveEncontrarUsuarioPeloEmail(){

        Optional<Usuario> encontrado = usuarioRepository.findByEmail("maria@teste.com");

        assertThat(encontrado).isPresent();
        assertThat(encontrado.get().getNome()).isEqualTo("Maria Teste");

    }

    @Test
    void deveEncontrarUsuarioPeloCpf(){

        Optional<Usuario> encontrado = usuarioRepository.findByCpf("52998224725");

        assertThat(encontrado.isPresent());
        assertThat(encontrado.get().getNome()).isEqualTo("Maria Teste");

    }

    @Test
    void deveRetornarVazioQuandoCpfNaoExiste(){

        Optional<Usuario> encontrado = usuarioRepository.findByCpf("43298709602");

        assertThat(encontrado).isEmpty();

    }

    @Test
    void deveRetornarVazioQuandoEmailNaoExiste(){

        Optional<Usuario> encontrado = usuarioRepository.findByEmail("ninguem@teste.com");

        assertThat(encontrado).isEmpty();

    }

}