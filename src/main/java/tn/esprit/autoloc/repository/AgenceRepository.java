package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.web.dto.ChiffreAffairesAgenceDTO;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface AgenceRepository extends JpaRepository<Agence, Long> {

    // Requete Keyword 3 : Agences ayant un contrat dont le montant total est superieur a un montant donne
    List<Agence> findDistinctByVehiculesReservationsContratMontantTotalGreaterThan(BigDecimal montant);

    // Requete JPQL 2 : Chiffre d'affaires (somme des montants de contrats) par agence
    @Query("""
            SELECT new tn.esprit.autoloc.web.dto.ChiffreAffairesAgenceDTO(
                a.idAgence, a.nom, a.ville, SUM(c.montantTotal)
            )
            FROM Agence a
            LEFT JOIN a.vehicules v
            LEFT JOIN v.reservations r
            LEFT JOIN r.contrat c
            GROUP BY a.idAgence, a.nom, a.ville
            ORDER BY SUM(c.montantTotal) DESC
            """)
    List<ChiffreAffairesAgenceDTO> getChiffreAffairesParAgence();
}
