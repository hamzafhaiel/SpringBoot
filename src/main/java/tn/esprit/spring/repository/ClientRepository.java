package tn.esprit.spring.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.spring.domain.Client;
import tn.esprit.spring.domain.CategorieVehicule;
import tn.esprit.spring.dto.ClientReservationVehiculeDTO;

import java.util.List;

public interface ClientRepository extends JpaRepository<Client, Long> {

    @Query("""
            select new tn.esprit.spring.dto.ClientReservationVehiculeDTO(
                c.idClient, c.nom, c.prenom, c.email, c.telephone, c.dateInscription,
                r.idReservation, r.statut, r.dateDebut, r.dateFin,
                v.immatriculation, v.marque, v.modele, v.categorie)
            from Client c
            join c.reservations r
            join r.vehicule v
            where lower(c.nom) = lower(:nom)
              and lower(c.prenom) = lower(:prenom)
              and v.categorie = :categorie
            order by c.idClient, r.dateDebut desc, r.idReservation desc
            """)
    List<ClientReservationVehiculeDTO> rechercherReservationsAvecVehicule(
            @Param("nom") String nom,
            @Param("prenom") String prenom,
            @Param("categorie") CategorieVehicule categorie);
}
