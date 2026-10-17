package com.test.rafael.thelibrary.Service;

import com.test.rafael.thelibrary.Entity.LiteraryGenre;
import com.test.rafael.thelibrary.Repository.LiteraryGenreRepository;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;
@Builder
@Service
@RequiredArgsConstructor
public class LiteraryGenreService {
    private final LiteraryGenreRepository literaryGenreRepository;

    public List<LiteraryGenre>getAll(){
        return literaryGenreRepository.findAll();
    }

    public LiteraryGenre create(LiteraryGenre literaryGenre){
        return literaryGenreRepository.save(literaryGenre);
    }

    public Optional<LiteraryGenre> getById(Long id){
        return literaryGenreRepository.findById(id);
    }

    public void delete(Long id){
        literaryGenreRepository.deleteById(id);
    }

    public Optional<LiteraryGenre> update(Long id, LiteraryGenre updatedLiteraryGenre){
        Optional<LiteraryGenre> optLiteraryGenre = literaryGenreRepository.findById(id);
        if(optLiteraryGenre.isPresent()){
            LiteraryGenre literaryGenre = optLiteraryGenre.get();
            literaryGenre.setName(updatedLiteraryGenre.getName());
            return Optional.of(literaryGenre);
        }
        return Optional.empty();
    }
}
