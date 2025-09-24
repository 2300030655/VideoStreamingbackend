package com.example.demo.controller;

import com.example.demo.entity.User;
import com.example.demo.entity.Movie;
import com.example.demo.entity.UserList;
import com.example.demo.entity.ListType;
import com.example.demo.service.UserListService;
import com.example.demo.service.UserService;
import com.example.demo.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/user-list")
@CrossOrigin(origins = "*")
public class UserListController {
    
    @Autowired
    private UserListService userListService;
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private MovieService movieService;
    
    @PostMapping("/add")
    public ResponseEntity<Map<String, Object>> addToList(@RequestBody Map<String, Object> requestData) {
        Map<String, Object> response = new HashMap<>();
        try {
            Long userId = Long.valueOf(requestData.get("userId").toString());
            Long movieId = Long.valueOf(requestData.get("movieId").toString());
            ListType listType = ListType.valueOf(requestData.get("listType").toString());
            
            User user = userService.getUserById(userId)
                    .orElseThrow(() -> new RuntimeException("User not found"));
            Movie movie = movieService.getMovieById(movieId)
                    .orElseThrow(() -> new RuntimeException("Movie not found"));
            
            UserList userList = userListService.addToList(user, movie, listType);
            
            response.put("success", true);
            response.put("message", "Added to " + listType.getDisplayName());
            response.put("userList", userList);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    @DeleteMapping("/remove")
    public ResponseEntity<Map<String, Object>> removeFromList(@RequestBody Map<String, Object> requestData) {
        Map<String, Object> response = new HashMap<>();
        try {
            Long userId = Long.valueOf(requestData.get("userId").toString());
            Long movieId = Long.valueOf(requestData.get("movieId").toString());
            ListType listType = ListType.valueOf(requestData.get("listType").toString());
            
            User user = userService.getUserById(userId)
                    .orElseThrow(() -> new RuntimeException("User not found"));
            Movie movie = movieService.getMovieById(movieId)
                    .orElseThrow(() -> new RuntimeException("Movie not found"));
            
            userListService.removeFromList(user, movie, listType);
            
            response.put("success", true);
            response.put("message", "Removed from " + listType.getDisplayName());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    @PostMapping("/toggle")
    public ResponseEntity<Map<String, Object>> toggleInList(@RequestBody Map<String, Object> requestData) {
        Map<String, Object> response = new HashMap<>();
        try {
            Long userId = Long.valueOf(requestData.get("userId").toString());
            Long movieId = Long.valueOf(requestData.get("movieId").toString());
            ListType listType = ListType.valueOf(requestData.get("listType").toString());
            
            User user = userService.getUserById(userId)
                    .orElseThrow(() -> new RuntimeException("User not found"));
            Movie movie = movieService.getMovieById(movieId)
                    .orElseThrow(() -> new RuntimeException("Movie not found"));
            
            userListService.toggleInList(user, movie, listType);
            
            boolean isInList = userListService.isInList(user, movie, listType);
            String message = isInList ? "Added to " : "Removed from ";
            
            response.put("success", true);
            response.put("message", message + listType.getDisplayName());
            response.put("isInList", isInList);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    @GetMapping("/user/{userId}/watchlist")
    public ResponseEntity<Map<String, Object>> getWatchlist(@PathVariable Long userId) {
        Map<String, Object> response = new HashMap<>();
        try {
            User user = userService.getUserById(userId)
                    .orElseThrow(() -> new RuntimeException("User not found"));
            
            List<UserList> watchlist = userListService.getWatchlist(user);
            
            response.put("success", true);
            response.put("watchlist", watchlist);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    @GetMapping("/user/{userId}/favorites")
    public ResponseEntity<Map<String, Object>> getFavorites(@PathVariable Long userId) {
        Map<String, Object> response = new HashMap<>();
        try {
            User user = userService.getUserById(userId)
                    .orElseThrow(() -> new RuntimeException("User not found"));
            
            List<UserList> favorites = userListService.getFavorites(user);
            
            response.put("success", true);
            response.put("favorites", favorites);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    @GetMapping("/user/{userId}/watched")
    public ResponseEntity<Map<String, Object>> getWatched(@PathVariable Long userId) {
        Map<String, Object> response = new HashMap<>();
        try {
            User user = userService.getUserById(userId)
                    .orElseThrow(() -> new RuntimeException("User not found"));
            
            List<UserList> watched = userListService.getWatched(user);
            
            response.put("success", true);
            response.put("watched", watched);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    @GetMapping("/user/{userId}/downloaded")
    public ResponseEntity<Map<String, Object>> getDownloaded(@PathVariable Long userId) {
        Map<String, Object> response = new HashMap<>();
        try {
            User user = userService.getUserById(userId)
                    .orElseThrow(() -> new RuntimeException("User not found"));
            
            List<UserList> downloaded = userListService.getDownloaded(user);
            
            response.put("success", true);
            response.put("downloaded", downloaded);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    @GetMapping("/user/{userId}/list/{listType}")
    public ResponseEntity<Map<String, Object>> getUserList(@PathVariable Long userId, @PathVariable String listType) {
        Map<String, Object> response = new HashMap<>();
        try {
            User user = userService.getUserById(userId)
                    .orElseThrow(() -> new RuntimeException("User not found"));
            
            ListType type = ListType.valueOf(listType.toUpperCase());
            List<UserList> userList = userListService.getUserList(user, type);
            
            response.put("success", true);
            response.put("listType", listType);
            response.put("userList", userList);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    @GetMapping("/user/{userId}/check/{movieId}/{listType}")
    public ResponseEntity<Map<String, Object>> checkInList(@PathVariable Long userId, @PathVariable Long movieId, @PathVariable String listType) {
        Map<String, Object> response = new HashMap<>();
        try {
            User user = userService.getUserById(userId)
                    .orElseThrow(() -> new RuntimeException("User not found"));
            Movie movie = movieService.getMovieById(movieId)
                    .orElseThrow(() -> new RuntimeException("Movie not found"));
            
            ListType type = ListType.valueOf(listType.toUpperCase());
            boolean isInList = userListService.isInList(user, movie, type);
            
            response.put("success", true);
            response.put("isInList", isInList);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
}