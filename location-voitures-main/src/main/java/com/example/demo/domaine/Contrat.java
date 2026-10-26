package com.example.demo.domaine;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Contrat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idContrat;

    private LocalDate dateSignature;
    private BigDecimal montantTotal;
    private boolean valide;

    @JsonIgnoreProperties("contrat")
    @OneToOne
    private Reservation reservation;

    // Cote fils : le paiement n'est pas ecrit dans le JSON du contrat (evite la boucle)
    @JsonBackReference
    @ManyToOne
    private Paiement paiement;


    @JsonProperty("idPaiement")
    public Long getIdPaiement() {
        return paiement == null ? null : paiement.getIdPaiement();
    }

    @JsonProperty("idPaiement")
    public void setIdPaiement(Long idPaiement) {
        if (idPaiement == null) {
            paiement = null;
            return;
        }
        Paiement reference = new Paiement();
        reference.setIdPaiement(idPaiement);
        paiement = reference;
    }
}