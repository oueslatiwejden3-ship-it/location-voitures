package com.example.demo.domaine;

import com.fasterxml.jackson.annotation.JsonIgnore;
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
public class Paiement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPaiement;

    private BigDecimal montant;
    private LocalDate datePaiement;

    @Enumerated(EnumType.STRING)
    private ModePaiement modePaiement;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    private Contrat contrat;

    // En JSON le contrat est expose par son id seul, ce qui evite le cycle Paiement -> Contrat -> paiements
    @JsonProperty("idContrat")
    public Long getIdContrat() {
        return contrat == null ? null : contrat.getIdContrat();
    }

    @JsonProperty("idContrat")
    public void setIdContrat(Long idContrat) {
        if (idContrat == null) {
            contrat = null;
            return;
        }
        Contrat reference = new Contrat();
        reference.setIdContrat(idContrat);
        contrat = reference;
    }
}