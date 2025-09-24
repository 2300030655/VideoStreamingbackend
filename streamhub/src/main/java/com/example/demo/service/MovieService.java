package com.example.demo.service;

import com.example.demo.entity.Movie;
import com.example.demo.entity.MovieCategory;
import com.example.demo.entity.ContentType;
import com.example.demo.repository.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class MovieService {
    
    @Autowired
    private MovieRepository movieRepository;
    
    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }
    
    public Optional<Movie> getMovieById(Long id) {
        return movieRepository.findById(id);
    }
    
    public List<Movie> searchMovies(String query) {
        return movieRepository.searchByKeyword(query);
    }
    
    public List<Movie> getMoviesByYear(Integer year) {
        return movieRepository.findByReleaseYear(year);
    }
    
    public List<Movie> getTopRatedMovies() {
        return movieRepository.findTopRatedMovies();
    }
    
    public List<Movie> getTrendingMovies() {
        return movieRepository.findTrendingMovies();
    }
    
    public List<Movie> getMoviesByCategory(MovieCategory category) {
        return movieRepository.findByCategory(category);
    }
    
    public List<Movie> getNewReleasesByCategory(MovieCategory category) {
        return movieRepository.findNewReleasesByCategory(category);
    }
    
    public List<Movie> getMoviesByContentType(ContentType contentType) {
        return movieRepository.findByContentType(contentType);
    }
    
    public List<Movie> getMoviesByLanguage(String language) {
        return movieRepository.findByLanguage(language);
    }
    
    public Movie createMovie(Movie movie) {
        movie.setCreatedAt(LocalDateTime.now());
        movie.setUpdatedAt(LocalDateTime.now());
        return movieRepository.save(movie);
    }
    
    public Movie updateMovie(Long id, Movie movieDetails) {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Movie not found with id: " + id));
        
        movie.setTitle(movieDetails.getTitle());
        movie.setDescription(movieDetails.getDescription());
        movie.setImageUrl(movieDetails.getImageUrl());
        movie.setVideoUrl(movieDetails.getVideoUrl());
        movie.setReleaseYear(movieDetails.getReleaseYear());
        movie.setRating(movieDetails.getRating());
        movie.setCategory(movieDetails.getCategory());
        movie.setContentType(movieDetails.getContentType());
        movie.setDuration(movieDetails.getDuration());
        movie.setLanguage(movieDetails.getLanguage());
        movie.setSubtitleLanguages(movieDetails.getSubtitleLanguages());
        movie.setQuality(movieDetails.getQuality());
        movie.setUpdatedAt(LocalDateTime.now());
        
        return movieRepository.save(movie);
    }
    
    public void deleteMovie(Long id) {
        movieRepository.deleteById(id);
    }
    
    public void incrementViewCount(Long id) {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Movie not found with id: " + id));
        
        movie.setViewCount(movie.getViewCount() + 1);
        movieRepository.save(movie);
    }
    
    public Movie getMovieWithVideoUrl(Long id) {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Movie not found with id: " + id));
        
        if (movie.getVideoUrl() == null || movie.getVideoUrl().isEmpty()) {
            throw new RuntimeException("Video URL not available for this movie");
        }
        
        return movie;
    }
}