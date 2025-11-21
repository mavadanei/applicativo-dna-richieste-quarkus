package it.present.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import io.quarkus.panache.common.Sort;
import it.present.dto.ModelloCommonDTO;
import it.present.entity.DnaMotivoCancellazione;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.*;
import java.util.stream.Collectors;

@ApplicationScoped
public class DnaMotivoCancellazioneRepository implements PanacheRepositoryBase<DnaMotivoCancellazione, String> {

    public Collection<ModelloCommonDTO> findMotiviCancellazione() {
        
        return listAll(Sort.by("idMotivo"))
            .stream()
            .map(motivo -> new ModelloCommonDTO(
                motivo.getIdMotivo(),
                motivo.getNomeDescrizione(),
                motivo.getDescrizione()
            ))
            .collect(Collectors.toList());
    }

    public String findDescrizioneById(String idMotivo) {
        DnaMotivoCancellazione motivo = findById(idMotivo);

        if (motivo != null) {
            return motivo.getDescrizione();
        }
        
        return null; 
    }

    public Collection<ModelloCommonDTO> findMotiviCancellazioneProroga() {
    
        List<String> idMotivi = List.of("01", "03");
        
        Sort sort = Sort.by("idMotivo");
        
        return list("idMotivo IN ?1", sort, idMotivi)
            .stream()
            .map(motivo -> new ModelloCommonDTO(
                motivo.getIdMotivo(),
                motivo.getNomeDescrizione(),
                motivo.getDescrizione()
            ))
            .collect(Collectors.toList());
    }
}