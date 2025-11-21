package it.present.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import io.quarkus.panache.common.Sort; // Importa questo
import it.present.dto.ModelloCommonDTO;
import it.present.entity.DnaMotivoAnnullamento;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.Collection;
import java.util.stream.Collectors;

@ApplicationScoped
public class DnaMotivoAnnullamentoRepository implements PanacheRepositoryBase<DnaMotivoAnnullamento, String> {

    public Collection<ModelloCommonDTO> findMotiviAnnullamento() {
        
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

        DnaMotivoAnnullamento motivo = findById(idMotivo);
        if (motivo != null) {
            return motivo.getDescrizione();
        }
        return null;
        
    }

}