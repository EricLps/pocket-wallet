package org.ericlps.pocketwallet.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.validator.constraints.br.CPF;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@ToString
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.UUID)
    @Setter(AccessLevel.NONE)
    private UUID id;

    @Column(name = "nome", nullable = false, length = 100)
    private String nome;

    @CPF(message = "CPF inválido")
    @Column(name = "cpf", nullable = false, length = 11, unique = true)
    private String cpf;

    @Column(name = "email", nullable = false, length = 100, unique = true)
    private String email;

    @Column(name = "senha_hash", nullable = false, length = 255)
    @ToString.Exclude
    private String senhaHash;

    @CreationTimestamp
    @Column(name = "criado_em", nullable = false, updatable = false)
    @Setter(AccessLevel.NONE)
    private Instant criadoEm;

    public Usuario(String nome, String cpf, String email, String senhaHash) {
        this.nome = nome;
        this.cpf = formatarCpf(cpf);
        this.email = formatarEmail(email);
        this.senhaHash = senhaHash;
    }

    public static String formatarEmail(String email) {

        String emailFormatado = email.toLowerCase();

        return emailFormatado.strip();

    }

    public void setEmail(String email) {

        this.email = formatarEmail(email);

    }

    public static String formatarCpf(String cpf) {

        String cpfFormatado = cpf.replaceAll("[^0-9]", "");

        if (cpfFormatado.length() != 11) {

            throw new IllegalArgumentException("CPF inválido");

        }

        return cpfFormatado;

    }

    public void setCpf(String cpf){

        this.cpf = formatarCpf(cpf);

    }

}
