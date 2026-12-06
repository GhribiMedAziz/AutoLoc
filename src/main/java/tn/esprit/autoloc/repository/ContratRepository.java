package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.domain.Contrat;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface ContratRepository extends JpaRepository<Contrat, Long> {

    Optional<Contrat> findByReservationIdReservation(Long idReservation);

    // Requete Keyword 1 : Liste des contrats d'un client par nom et prenom
    List<Contrat> findByReservationClientNomIgnoreCaseAndReservationClientPrenomIgnoreCase(String nom, String prenom);

    // Requete JPQL 3 : Contrats arrivant a echeance sous N heures (entre aujourd'hui et date limite)
    @Query("""
            SELECT c FROM Contrat c
            WHERE c.valide = true
              AND c.reservation.dateFin BETWEEN :dateDebut AND :dateFin
            ORDER BY c.reservation.dateFin ASC
            """)
    List<Contrat> findContratsExpirantEntre(
            @Param("dateDebut") LocalDate dateDebut,
            @Param("dateFin") LocalDate dateFin);
}
