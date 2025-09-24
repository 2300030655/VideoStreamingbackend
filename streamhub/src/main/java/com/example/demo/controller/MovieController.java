package com.example.demo.controller;

import com.example.demo.entity.Movie;
import com.example.demo.entity.MovieCategory;
import com.example.demo.entity.ContentType;
import com.example.demo.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/movies")
@CrossOrigin(origins = "*")
public class MovieController {
    
    @Autowired
    private MovieService movieService;
    
    @GetMapping
    public List<Movie> getAllMovies() {
        return movieService.getAllMovies();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Movie> getMovieById(@PathVariable Long id) {
        Optional<Movie> movie = movieService.getMovieById(id);
        return movie.map(ResponseEntity::ok)
                   .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/search")
    public List<Movie> searchMovies(@RequestParam String q) {
        return movieService.searchMovies(q);
    }
    
    @GetMapping("/{id}/video")
    public ResponseEntity<Map<String, Object>> getMovieVideo(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            Movie movie = movieService.getMovieWithVideoUrl(id);
            response.put("success", true);
            response.put("videoUrl", movie.getVideoUrl());
            response.put("title", movie.getTitle());
            response.put("duration", movie.getDuration());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    @GetMapping("/trending")
    public List<Movie> getTrendingMovies() {
        return movieService.getTrendingMovies();
    }
    
    @GetMapping("/category/{category}")
    public ResponseEntity<List<Movie>> getMoviesByCategory(@PathVariable String category) {
        try {
            MovieCategory movieCategory = MovieCategory.valueOf(category.toUpperCase());
            List<Movie> movies = movieService.getMoviesByCategory(movieCategory);
            return ResponseEntity.ok(movies);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/category/{category}/new-releases")
    public ResponseEntity<List<Movie>> getNewReleasesByCategory(@PathVariable String category) {
        try {
            MovieCategory movieCategory = MovieCategory.valueOf(category.toUpperCase());
            List<Movie> movies = movieService.getNewReleasesByCategory(movieCategory);
            return ResponseEntity.ok(movies);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/content-type/{contentType}")
    public ResponseEntity<List<Movie>> getMoviesByContentType(@PathVariable String contentType) {
        try {
            ContentType type = ContentType.valueOf(contentType.toUpperCase());
            List<Movie> movies = movieService.getMoviesByContentType(type);
            return ResponseEntity.ok(movies);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/language/{language}")
    public List<Movie> getMoviesByLanguage(@PathVariable String language) {
        return movieService.getMoviesByLanguage(language);
    }
    
    @GetMapping("/year/{year}")
    public List<Movie> getMoviesByYear(@PathVariable Integer year) {
        return movieService.getMoviesByYear(year);
    }
    
    @GetMapping("/top-rated")
    public List<Movie> getTopRatedMovies() {
        return movieService.getTopRatedMovies();
    }
    
    @PostMapping("/{id}/watch")
    public ResponseEntity<Map<String, Object>> watchMovie(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            movieService.incrementViewCount(id);
            Optional<Movie> movie = movieService.getMovieById(id);
            
            response.put("success", true);
            response.put("message", "View count incremented");
            response.put("movie", movie.orElse(null));
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    @PostMapping
    public Movie createMovie(@RequestBody Movie movie) {
        return movieService.createMovie(movie);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Movie> updateMovie(@PathVariable Long id, @RequestBody Movie movie) {
        try {
            Movie updatedMovie = movieService.updateMovie(id, movie);
            return ResponseEntity.ok(updatedMovie);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteMovie(@PathVariable Long id) {
        try {
            movieService.deleteMovie(id);
            return ResponseEntity.ok("Movie deleted successfully");
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}