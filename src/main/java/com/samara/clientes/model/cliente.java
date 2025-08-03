package com.samara.clientes.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data // cria getters, setters, toString, equals e hashCode
@NoArgsConstructor
@AllArgsConstructor
public class cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    @OneToOne(cascade = CascadeType.ALL)
    private endereco endereco;
}
