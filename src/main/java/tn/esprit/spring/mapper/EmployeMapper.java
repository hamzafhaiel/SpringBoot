package tn.esprit.spring.mapper;

import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import tn.esprit.spring.domain.Agence;
import tn.esprit.spring.domain.Employe;
import tn.esprit.spring.dto.EmployeCreationDTO;
import tn.esprit.spring.dto.EmployeRequest;
import tn.esprit.spring.dto.ReferencesDTO.AgenceRef;

@Mapper(componentModel = "spring", uses = AutoLocRequestMapper.class,
        injectionStrategy = InjectionStrategy.CONSTRUCTOR, unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface EmployeMapper {

    @Mapping(target = "idEmploye", ignore = true)
    Employe toEntity(EmployeRequest demande);

    EmployeCreationDTO toCreationDto(Employe employe);

    AgenceRef toReference(Agence agence);
}
