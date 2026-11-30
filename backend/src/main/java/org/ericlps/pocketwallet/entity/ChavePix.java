package org.ericlps.pocketwallet.entity;

import jakarta.persistence.*;
import lombok.*;
import org.ericlps.pocketwallet.entity.enums.TipoChavePix;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@ToString
@Table(name = "chaves_pix")
public class ChavePix {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false, updatable = false)
    @Setter(AccessLevel.NONE)
    private UUID id;

    @Column(name = "chave", nullable = false, unique = true)
    private String chave;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo", nullable = false)
    private TipoChavePix tipo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "conta_id", referencedColumnName = "id", nullable = false)
    @ToString.Exclude
    private Conta conta;

    @CreationTimestamp
    @Column(name = "criado_em", nullable = false, updatable = false)
    @Setter(AccessLevel.NONE)
    private Instant criadoEm;

    public ChavePix(String chave, TipoChavePix tipo, Conta conta) {
        this.chave = chave;
        this.tipo = tipo;
        this.conta = conta;
    }
}

