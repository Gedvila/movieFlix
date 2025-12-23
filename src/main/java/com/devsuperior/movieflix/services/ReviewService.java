package com.devsuperior.movieflix.services;

import com.devsuperior.movieflix.dto.ReviewDTO;
import com.devsuperior.movieflix.entities.Movie;
import com.devsuperior.movieflix.entities.Review;
import com.devsuperior.movieflix.entities.User;
import com.devsuperior.movieflix.repositories.MovieRepository;
import com.devsuperior.movieflix.repositories.ReviewRepository;
import com.devsuperior.movieflix.repositories.UserRepository;
import jakarta.validation.ValidationException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.MethodArgumentNotValidException;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final MovieRepository movieRepository;
    private final UserRepository userRepository;
    public ReviewService(ReviewRepository reviewRepository, MovieRepository movieRepository, UserRepository userRepository){
        this.reviewRepository = reviewRepository;
        this.movieRepository = movieRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public ReviewDTO insert(ReviewDTO dto){
        try {
            Review entity = new Review();

            entity.setText(dto.getText());

            Movie movie = movieRepository.getReferenceById(dto.getMovieId());
            entity.setMovie(movie);

            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            Jwt jwtPrincipal = (Jwt) authentication.getPrincipal();
            String username = jwtPrincipal.getClaim("username");

            User user = userRepository.findByEmail(username);
            entity.setUser(user);

            entity = reviewRepository.save(entity);

            return new ReviewDTO(entity);
        } catch (Exception e){
            throw new ValidationException("Dados inválidos");
        }
    }

    @Transactional(readOnly = true)
    public ReviewDTO findById(Long id){
        Review entity = reviewRepository.getReferenceById(id);
        return new ReviewDTO(entity);
    }
}
