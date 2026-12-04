package org.ericlps.pocketwallet.services;

import lombok.RequiredArgsConstructor;
import org.ericlps.pocketwallet.dto.CadastroResponse;
import org.ericlps.pocketwallet.dto.UsuarioRequest;
import org.ericlps.pocketwallet.dto.UsuarioResponse;
import org.ericlps.pocketwallet.entity.Conta;
import org.ericlps.pocketwallet.entity.Usuario;
import org.ericlps.pocketwallet.mapper.UsuarioMapper;
import org.ericlps.pocketwallet.repositories.ContaRepository;
import org.ericlps.pocketwallet.repositories.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final ContaRepository contaRepository;
    private final UsuarioMapper usuarioMapper;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public CadastroResponse cadastrarUsuario(UsuarioRequest request){
        validarDuplicidade(request);

        String senhaHash = passwordEncoder.encode(request.senha());
        Usuario usuario = new Usuario(request.nome(),request.cpf(),request.email(),senhaHash);

        Conta conta = contaRepository.saveAndFlush(new Conta(usuario));

        return new CadastroResponse(usuarioMapper.toResponse(usuarioRepository.save(usuario)), conta.getNumeroConta());

    }

    public void validarDuplicidade(UsuarioRequest request){

        if(usuarioRepository.existsByCpf(Usuario.formatarCpf(request.cpf()))){

            throw new IllegalStateException("Já existe um usuário cadastrado com esse CPF");

        }

        if(usuarioRepository.existsByEmail(Usuario.formatarEmail(request.email()))){

            throw new IllegalStateException("Já existe um usuário cadastrado com esse Email");

        }

    }

}
