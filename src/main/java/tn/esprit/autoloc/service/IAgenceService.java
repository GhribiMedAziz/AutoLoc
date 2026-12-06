package tn.esprit.autoloc.service;

import tn.esprit.autoloc.web.dto.AgenceDTO;
import tn.esprit.autoloc.web.dto.ChiffreAffairesAgenceDTO;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface IAgenceService {

    List<AgenceDTO> findAll();

    Optional<AgenceDTO> findById(Long id);

    AgenceDTO save(AgenceDTO agenceDTO);

    void deleteById(Long id);

    List<AgenceDTO> findAgencesAvecContratMontantSuperieurA(BigDecimal montant);

    List<ChiffreAffairesAgenceDTO> getChiffreAffairesParAgence();
}
