package it.present.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import io.quarkus.panache.common.Sort;
import it.present.dto.ModelloCommonDTO;
import it.present.entity.SDIReati;

import jakarta.enterprise.context.ApplicationScoped;

import java.util.Collection;
import java.util.stream.Collectors;

@ApplicationScoped
public class SDIReatiRepository implements PanacheRepositoryBase<SDIReati, String> {

    public Collection<ModelloCommonDTO> findMotiviPrelievo() {
        
        return listAll(Sort.by("descrizione"))
            .stream()
            .map(reato -> {
                ModelloCommonDTO dto = new ModelloCommonDTO();
                dto.setIdValue(reato.getIdReato());
                dto.setValue(reato.getDescrizione());
                return dto;
            })
            .collect(Collectors.toList());
    }
}