package org.ericlps.pocketwallet.repositories;

import org.ericlps.pocketwallet.entity.Conta;
import org.ericlps.pocketwallet.entity.Usuario;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class ContaRepositoryTest {

    @Autowired
    private ContaRepository contaRepository;
    @Autowired
    private UsuarioRepository usuarioRepository;

    @Test
    void deveEncontrarContaPeloNumero(){

        Usuario usuario = new Usuario("Maria Teste", "529.982.247-25", "Maria@Teste.com", "hash-falso");
        usuarioRepository.save(usuario);

        Conta conta = new Conta(usuario);
        contaRepository.saveAndFlush(conta);
        Integer numero = conta.getNumeroConta();

        Optional<Conta> encontrada = contaRepository.findByNumeroConta(numero);

        assertThat(numero).isNotNull();
        assertThat(encontrada).isPresent();
        assertThat(encontrada.get().getUsuario().getNome()).isEqualTo("Maria Teste");

    }

    @Test
    void deveRetornarVazioQuandoNumeroContaNaoExiste(){

        Optional<Conta> encontrado = contaRepository.findByNumeroConta(0);

        assertThat(encontrado).isEmpty();

    }

}