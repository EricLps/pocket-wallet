package org.ericlps.pocketwallet.repositories;

import org.ericlps.pocketwallet.entity.ChavePix;
import org.ericlps.pocketwallet.entity.Conta;
import org.ericlps.pocketwallet.entity.Usuario;
import org.ericlps.pocketwallet.entity.enums.TipoChavePix;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class ChavePixRepositoryTest {

    //Conta com Chave PIX CPF e EMAIL
    private Usuario usuario;
    private Conta conta;

    //Conta sem Chave PIX
    private Usuario usuario2;
    private Conta conta2;

    @Autowired
    private ChavePixRepository chavePixRepository;
    @Autowired
    private ContaRepository contaRepository;
    @Autowired
    private UsuarioRepository usuarioRepository;

    @BeforeEach
    void setUp() {

        //CONTA MARIA COM CHAVE PIX

        usuario = new Usuario("Maria Teste", "529.982.247-25", "Maria@Teste.com", "hash-falso");
        usuarioRepository.save(usuario);

        conta = new Conta(usuario);
        contaRepository.save(conta);

        chavePixRepository.saveAll(List.of(
                new ChavePix("maria@teste.com", TipoChavePix.EMAIL, conta),
                new ChavePix("52998224725", TipoChavePix.CPF, conta)
        ));

        //CONTA JOAO SEM CHAVE PIX

        usuario2 = new Usuario("Joao Teste", "345.234.523-23", "Joao@Teste.com", "hash-falso");
        usuarioRepository.save(usuario2);

        conta2 = new Conta(usuario2);
        contaRepository.save(conta2);

    }

    @Test
    void deveRetornarTrueSeChaveExiste() {

        boolean existe = chavePixRepository.existsByChave("52998224725");

        assertThat(existe).isTrue();

    }

    @Test
    void deveRetornarFalseQuandoChaveNaoExiste() {

        boolean existe = chavePixRepository.existsByChave("11122233344");

        assertThat(existe).isFalse();

    }

    @Test
    void deveEncontrarContaPelaChave() {

        Optional<ChavePix> encontrada = chavePixRepository.findByChave("52998224725");

        assertThat(encontrada).isPresent();
        assertThat(encontrada.get().getConta().getUsuario().getNome()).isEqualTo("Maria Teste");

    }

    @Test
    void deveRetornarVazioSeNaoEncontrarContaPelaChave() {

        Optional<ChavePix> encontrada = chavePixRepository.findByChave("11122233344");

        assertThat(encontrada).isEmpty();

    }

    @Test
    void deveEncontrarChavesPeloIdConta() {

        List<ChavePix> encontradas = chavePixRepository.findChavesByContaId(conta.getId());

        assertThat(encontradas).hasSize(2);

    }

    @Test
    void deveRetornarVazioAoEncontrarChavesPeloIdConta() {

        List<ChavePix> encontradas = chavePixRepository.findChavesByContaId(conta2.getId());

        assertThat(encontradas).isEmpty();

    }

}