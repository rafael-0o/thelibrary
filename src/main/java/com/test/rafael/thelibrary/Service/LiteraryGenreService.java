package com.test.rafael.thelibrary.Service;

import com.test.rafael.thelibrary.Entity.LiteraryGenre;
import com.test.rafael.thelibrary.Exception.LiteraryGenreNotFoundException;
import com.test.rafael.thelibrary.Repository.LiteraryGenreRepository;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
@Builder
@Service
@RequiredArgsConstructor
public class LiteraryGenreService {
    private final LiteraryGenreRepository literaryGenreRepository;

    public Page<LiteraryGenre> getAll(Pageable pageable){
        return literaryGenreRepository.findAll(pageable);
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

    public LiteraryGenre update(Long id, LiteraryGenre updatedLiteraryGenre){
        LiteraryGenre literaryGenre = literaryGenreRepository.findById(id)
                .orElseThrow(() -> new LiteraryGenreNotFoundException("Gênero literário não encontrado com id: " + id));
        literaryGenre.setName(updatedLiteraryGenre.getName());
        return literaryGenre;
    }
}
