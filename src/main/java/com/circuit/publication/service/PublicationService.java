package com.circuit.publication.service;

import com.circuit.publication.client.CommentClient;
import com.circuit.publication.domain.Publication;
import com.circuit.publication.execeptions.FallbackException;
import com.circuit.publication.mapper.PublicationMapper;
import com.circuit.publication.repository.PublicationRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class PublicationService {

    @Autowired
    private PublicationRepository publicationRepository;

    @Autowired
    private CommentService commentService;

    @Autowired
    private PublicationMapper publicationMapper;

    public void insert(Publication publication){
        publicationRepository.save(publicationMapper.toPublicationentity(publication));
    }

    public List<Publication> findAll(){
        var publications = publicationRepository.findAll();
        return publications.stream().map(publicationMapper::toPublication).toList();
    }


    public Publication findById(String id){
        var publication = publicationRepository.findById(id)
                .map(publicationMapper::toPublication)
                .orElseThrow(RuntimeException::new);

        var comments = commentService.getComments(id);

        publication.setComments(comments);

        return publication;
    }


}
