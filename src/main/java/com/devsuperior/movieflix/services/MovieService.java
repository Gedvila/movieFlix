package com.devsuperior.movieflix.services;

import com.devsuperior.movieflix.dto.MovieCardDTO;
import com.devsuperior.movieflix.dto.MovieDetailsDTO;
import com.devsuperior.movieflix.entities.Movie;
import com.devsuperior.movieflix.repositories.MovieRepository;
import com.devsuperior.movieflix.services.exceptions.ResourceNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
public class MovieService {

    private final MovieRepository movieRepository;
    public MovieService(MovieRepository movieRepository){
        this.movieRepository = movieRepository;
    }

    @Transactional
    public MovieDetailsDTO findById(Long id){
        try {
            Movie movie = movieRepository.getReferenceById(id);
            return new MovieDetailsDTO(movie);
        } catch (Exception e){
            throw new ResourceNotFoundException("Id inválido");
        }
    }

    @Transactional
    public Page<MovieCardDTO> findByGenre(Pageable pageable, Long genreId){
        Page<Movie> list = movieRepository.findByGenre(pageable,genreId);
        return list.map(MovieCardDTO :: new);
    }
}
