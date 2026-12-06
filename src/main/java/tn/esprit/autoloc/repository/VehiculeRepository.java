package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.Vehicule;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {

    boolean existsByImmatriculation(String immatriculation);

    // Requete JPQL 1 : Vehicules disponibles pour une ville, une categorie et une periode donnees, en excluant ceux ayant une reservation chevauchante
    @Query("""
            SELECT v FROM Vehicule v
            WHERE LOWER(v.agence.ville) = LOWER(:ville)
              AND v.categorie = :categorie
              AND v.statut = tn.esprit.autoloc.domain.StatutVehicule.DISPONIBLE
              AND v.idVehicule NOT IN (
                  SELECT r.vehicule.idVehicule FROM Reservation r
                  WHERE r.statut <> tn.esprit.autoloc.domain.StatutReservation.ANNULEE
                    AND r.dateDebut <= :dateFin
                    AND r.dateFin >= :dateDebut
              )
            """)
    List<Vehicule> findAvailableVehicules(
            @Param("ville") String ville,
            @Param("categorie") CategorieVehicule categorie,
            @Param("dateDebut") LocalDate dateDebut,
            @Param("dateFin") LocalDate dateFin);
}
