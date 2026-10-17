package com.test.rafael.thelibrary.Controller;

import com.test.rafael.thelibrary.Controller.Request.LiteraryGenreRequest;
import com.test.rafael.thelibrary.Controller.Response.LiteraryGenreResponse;
import com.test.rafael.thelibrary.Entity.LiteraryGenre;
import com.test.rafael.thelibrary.Mapper.BookMapper;
import com.test.rafael.thelibrary.Mapper.LiteraryGenreMapper;
import com.test.rafael.thelibrary.Service.LiteraryGenreService;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

import static com.test.rafael.thelibrary.Mapper.LiteraryGenreMapper.toLiteraryGenre;
import static com.test.rafael.thelibrary.Mapper.LiteraryGenreMapper.toLiteraryGenreResponse;

@RestController
@RequestMapping("/thelibrary/literarygenre")
@RequiredArgsConstructor
public class LiteraryGenreController {
    private final LiteraryGenreService literaryGenreService;
    @PostMapping("/create")
    public ResponseEntity<LiteraryGenreResponse> create(@Valid @RequestBody LiteraryGenreRequest literaryGenreRequest){
        LiteraryGenre newLiteraryGenre = toLiteraryGenre(literaryGenreRequest);
        LiteraryGenre savedLiteraryGenre = literaryGenreService.create(newLiteraryGenre);
        return ResponseEntity.status(HttpStatus.CREATED).body(toLiteraryGenreResponse(savedLiteraryGenre));
    }
    @GetMapping("/get")
    public ResponseEntity<List<LiteraryGenreResponse>> getAll(){
        List<LiteraryGenreResponse> literaryGenreResponses = literaryGenreService.getAll()
                .stream()
                .map(literaryGenre -> toLiteraryGenreResponse(literaryGenre))
                .toList();
        return ResponseEntity.ok(literaryGenreResponses);
    }
    @GetMapping("/get/{id}")
    public ResponseEntity<LiteraryGenreResponse> getById(@PathVariable Long id){
        return literaryGenreService.getById(id)
                .map(literaryGenre-> ResponseEntity.ok(toLiteraryGenreResponse(literaryGenre)))
                .orElse(ResponseEntity.notFound().build());
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<LiteraryGenreResponse> update(@PathVariable Long id, @Valid @RequestBody LiteraryGenreRequest literaryGenreRequest){
        return literaryGenreService.update(id,LiteraryGenreMapper.toLiteraryGenre(literaryGenreRequest))
                .map(literaryGenre -> ResponseEntity.ok(LiteraryGenreMapper.toLiteraryGenreResponse(literaryGenre)))
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        Optional<LiteraryGenre> optionalLiteraryGenre = literaryGenreService.getById(id);
        if(optionalLiteraryGenre.isPresent()){
            literaryGenreService.delete(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
