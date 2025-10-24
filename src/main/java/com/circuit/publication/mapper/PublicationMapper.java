package com.circuit.publication.mapper;

import com.circuit.publication.controller.request.PublicationRequest;
import com.circuit.publication.domain.Publication;
import com.circuit.publication.repository.entity.PublicationEntity;
import org.mapstruct.Mapper;
import org.springframework.stereotype.Component;

@Component
@Mapper(componentModel = "spring")
public interface PublicationMapper {

    PublicationEntity toPublicationentity(Publication publication);

    Publication toPublication(PublicationEntity publicationEntity);

    Publication toPublication(PublicationRequest publicationRequest);
}
