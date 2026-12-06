package tn.esprit.autoloc.repository;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.web.dto.ClientTopDTO;

import java.util.List;
import java.util.Optional;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {

    Optional<Client> findByEmail(String email);

    boolean existsByEmail(String email);

    // Requete JPQL 4 : Top N clients par nombre de reservations
    @Query("""
            SELECT new tn.esprit.autoloc.web.dto.ClientTopDTO(
                c.idClient, c.nom, c.prenom, c.email, COUNT(r)
            )
            FROM Client c
            LEFT JOIN c.reservations r
            GROUP BY c.idClient, c.nom, c.prenom, c.email
            ORDER BY COUNT(r) DESC
            """)
    List<ClientTopDTO> findTopClientsByReservations(Pageable pageable);
}
