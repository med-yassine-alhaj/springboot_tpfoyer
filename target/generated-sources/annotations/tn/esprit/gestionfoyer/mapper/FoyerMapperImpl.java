package tn.esprit.gestionfoyer.mapper;

import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import tn.esprit.gestionfoyer.DTO.FoyerDTO;
import tn.esprit.gestionfoyer.entities.Foyer;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-11-11T23:44:30+0100",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.14 (JetBrains s.r.o.)"
)
@Component
public class FoyerMapperImpl implements FoyerMapper {

    @Override
    public FoyerDTO foyerToDTO(Foyer foyer) {
        if ( foyer == null ) {
            return null;
        }

        FoyerDTO foyerDTO = new FoyerDTO();

        foyerDTO.setName( foyer.getNomFoyer() );
        foyerDTO.setCapacity( foyer.getCapaciteFoyer() );

        return foyerDTO;
    }
}
