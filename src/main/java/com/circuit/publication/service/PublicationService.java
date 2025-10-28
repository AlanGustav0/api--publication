package com.circuit.publication.service;

import com.circuit.publication.client.CommentClient;
import com.circuit.publication.domain.Publication;
import com.circuit.publication.mapper.PublicationMapper;
import com.circuit.publication.repository.PublicationRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PublicationService {

    @Autowired
    private PublicationRepository publicationRepository;

    @Autowired
    private CommentClient commentClient;

    @Autowired
    private PublicationMapper publicationMapper;

    public void insert(Publication publication){
        publicationRepository.save(publicationMapper.toPublicationentity(publication));
    }

    public List<Publication> findAll(){
        var publications = publicationRepository.findAll();
        return publications.stream().map(publicationMapper::toPublication).toList();
    }

    @CircuitBreaker(name = "comments")
    public Publication findById(String id){
        var publication = publicationRepository.findById(id)
                .map(publicationMapper::toPublication)
                .orElseThrow(RuntimeException::new);

        var comments = commentClient.getComments(id);

        publication.setComments(comments);

        return publication;
    }
}
