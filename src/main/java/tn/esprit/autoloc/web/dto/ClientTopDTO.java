package tn.esprit.autoloc.web.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "DTO representant un client classe par son nombre de reservations")
public class ClientTopDTO {

    @Schema(description = "Identifiant du client", example = "1")
    private Long idClient;

    @Schema(description = "Nom du client", example = "Ben Ali")
    private String nom;

    @Schema(description = "Prenom du client", example = "Sami")
    private String prenom;

    @Schema(description = "Email du client", example = "sami.benali@esprit.tn")
    private String email;

    @Schema(description = "Nombre total de reservations effectuees", example = "4")
    private Long nombreReservations;
}
