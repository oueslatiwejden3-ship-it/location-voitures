package com.example.demo;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

@SpringBootTest
@AutoConfigureMockMvc
class LocationApiTest {

    @Autowired private MockMvc mvc;

    private long creer(String url, String json, String idField) throws Exception {
        MvcResult res = mvc.perform(post(url).contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isCreated())
                .andReturn();
        Number id = JsonPath.read(res.getResponse().getContentAsString(), "$." + idField);
        return id.longValue();
    }

    @Test
    void parcoursComplet_agenceVehiculeClientPaiementReservationContrat() throws Exception {
        long idAgence = creer("/agences/add",
                "{\"nom\":\"AutoLoc Centre\",\"ville\":\"Tunis\",\"adresse\":\"Av. Habib Bourguiba\",\"telephone\":\"71000000\"}",
                "idAgence");
        long idGps = creer("/equipements/add", "{\"libelle\":\"GPS\"}", "idEquipement");

        long idVehicule = creer("/vehicules/add",
                "{\"immatriculation\":\"123 TU 4567\",\"marque\":\"Peugeot\",\"modele\":\"208\",\"categorie\":\"CITADINE\","
                        + "\"tarifJournalier\":90,\"agence\":{\"idAgence\":" + idAgence + "},"
                        + "\"equipements\":[{\"idEquipement\":" + idGps + "}]}",
                "idVehicule");

        mvc.perform(get("/vehicules/get/" + idVehicule))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.statut").value("DISPONIBLE"))
                .andExpect(jsonPath("$.agence.nom").value("AutoLoc Centre"))
                .andExpect(jsonPath("$.equipements[0].libelle").value("GPS"));

        long idEmploye = creer("/employes/add",
                "{\"nom\":\"Ben Ali\",\"prenom\":\"Sami\",\"role\":\"AGENT\",\"agence\":{\"idAgence\":" + idAgence + "}}",
                "idEmploye");
        mvc.perform(get("/employes/get/" + idEmploye))
                .andExpect(jsonPath("$.agence.ville").value("Tunis"));

        long idClient = creer("/clients/add",
                "{\"nom\":\"Trabelsi\",\"prenom\":\"Amine\",\"email\":\"amine@example.com\",\"numPermis\":\"P-001\"}",
                "idClient");

        // Paiement = parent : il existe avant ses contrats
        long idPaiement = creer("/paiements/add",
                "{\"montant\":100,\"modePaiement\":\"CARTE\"}",
                "idPaiement");

        long idReservation = creer("/reservations/add",
                "{\"dateDebut\":\"2026-11-01\",\"dateFin\":\"2026-11-05\","
                        + "\"vehicule\":{\"idVehicule\":" + idVehicule + "},\"client\":{\"idClient\":" + idClient + "},"
                        + "\"contrat\":{\"dateSignature\":\"2026-10-30\",\"montantTotal\":360,\"valide\":true,"
                        + "\"idPaiement\":" + idPaiement + "}}",
                "idReservation");

        MvcResult res = mvc.perform(get("/reservations/get/" + idReservation))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.statut").value("EN_ATTENTE"))
                .andExpect(jsonPath("$.client.nom").value("Trabelsi"))
                .andExpect(jsonPath("$.vehicule.marque").value("Peugeot"))
                .andExpect(jsonPath("$.contrat.idPaiement").value(idPaiement))
                .andReturn();
        Number idContrat = JsonPath.read(res.getResponse().getContentAsString(), "$.contrat.idContrat");


        long idContrat2 = creer("/contrats/add",
                "{\"dateSignature\":\"2026-11-02\",\"montantTotal\":50,\"valide\":false,\"idPaiement\":" + idPaiement + "}",
                "idContrat");

        mvc.perform(get("/paiements/get/" + idPaiement))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.contrats", hasSize(2)));
        mvc.perform(get("/contrats/get/" + idContrat))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.idPaiement").value(idPaiement))
                .andExpect(jsonPath("$.reservation.idReservation").value(idReservation));

        // orphanRemoval : supprimer un contrat le retire du paiement
        mvc.perform(delete("/contrats/delete/" + idContrat2)).andExpect(status().isNoContent());
        mvc.perform(get("/paiements/get/" + idPaiement)).andExpect(jsonPath("$.contrats", hasSize(1)));

        // Cascade ALL : supprimer la reservation supprime son contrat
        mvc.perform(delete("/reservations/delete/" + idReservation)).andExpect(status().isNoContent());
        mvc.perform(get("/contrats/get/" + idContrat)).andExpect(status().isNotFound());
        mvc.perform(get("/paiements/get/" + idPaiement)).andExpect(jsonPath("$.contrats", hasSize(0)));

        // L'agence peut etre supprimee, ses vehicules et employes restent
        mvc.perform(delete("/agences/delete/" + idAgence)).andExpect(status().isNoContent());
        mvc.perform(get("/vehicules/get/" + idVehicule))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.agence").doesNotExist());
    }

    @Test
    void update_modifieLesChampsSansToucherAuxAssociations() throws Exception {
        long id = creer("/equipements/add", "{\"libelle\":\"Siege bebe\"}", "idEquipement");

        mvc.perform(put("/equipements/update").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"idEquipement\":" + id + ",\"libelle\":\"Siege enfant\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.libelle").value("Siege enfant"));
    }

    @Test
    void idInconnu_renvoie404() throws Exception {
        mvc.perform(get("/clients/get/999999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Client introuvable : 999999"));
    }

    @Test
    void reservationAvecDatesInversees_renvoie400() throws Exception {
        mvc.perform(post("/reservations/add").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"dateDebut\":\"2026-11-05\",\"dateFin\":\"2026-11-01\"}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void contratSansPaiement_renvoie400() throws Exception {
        mvc.perform(post("/contrats/add").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"dateSignature\":\"2026-11-02\",\"montantTotal\":50,\"valide\":false}"))
                .andExpect(status().isBadRequest());
    }
}