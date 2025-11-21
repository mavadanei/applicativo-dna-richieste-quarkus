package it.present.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import io.quarkus.panache.common.Sort;
import it.present.dto.ModelloCommonDTO;
import it.present.entity.DnaMotivoRipetizione;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.*;
import java.util.stream.Collectors;

@ApplicationScoped
public class DnaMotivoRipetizioneRepository implements PanacheRepositoryBase<DnaMotivoRipetizione, String> {

    public Collection<ModelloCommonDTO> findMotiviRipetizione() {
        
        return listAll(Sort.by("idMotivo"))
            .stream()
            .map(motivo -> new ModelloCommonDTO(
                motivo.getIdMotivo(),
                motivo.getNomeDescrizione(),
                motivo.getDescrizione()
            ))
            .collect(Collectors.toList());
    }

}