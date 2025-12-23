package com.devsuperior.movieflix.controllers;

import com.devsuperior.movieflix.dto.MovieCardDTO;
import com.devsuperior.movieflix.dto.MovieDetailsDTO;
import com.devsuperior.movieflix.services.MovieService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/movies")
public class MovieController {

    private final MovieService movieService;
    public MovieController(MovieService movieService){
        this.movieService = movieService;
    }

    @GetMapping(value = "/{id}")
    @PreAuthorize("hasAnyRole('ROLE_MEMBER','ROLE_VISITOR')")
    public ResponseEntity<MovieDetailsDTO> findById(@PathVariable Long id){
        MovieDetailsDTO movie = movieService.findById(id);
        return ResponseEntity.ok().body(movie);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ROLE_MEMBER','ROLE_VISITOR')")
    public ResponseEntity<Page<MovieCardDTO>> findByGenre(Pageable pageable, @RequestParam(value = "genreId",defaultValue = "") Long genreId){
        Page<MovieCardDTO> result = movieService.findByGenre(pageable,genreId);
        return ResponseEntity.ok().body(result);
    }
}
