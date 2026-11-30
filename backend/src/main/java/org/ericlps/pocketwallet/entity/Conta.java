package org.ericlps.pocketwallet.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.Generated;
import org.hibernate.generator.EventType;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@ToString
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "contas")
public class Conta {

    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.UUID)
    @Setter(AccessLevel.NONE)
    private UUID id;

    @Generated(event = EventType.INSERT)
    @Column(name = "numero_conta", nullable = false, unique = true, insertable = false, updatable = false)
    @Setter(AccessLevel.NONE)
    private Integer numeroConta;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id", referencedColumnName = "id", nullable = false)
    @ToString.Exclude
    private Usuario usuario;

    @Column(name = "saldo",  precision = 18, scale = 2)
    private BigDecimal saldo = BigDecimal.ZERO;

    @CreationTimestamp
    @Column(name = "criado_em", nullable = false, updatable = false)
    @Setter(AccessLevel.NONE)
    private Instant criadoEm;

    public Conta(Usuario usuario) {
        this.usuario = usuario;
    }


}
