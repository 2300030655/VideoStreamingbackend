package com.example.demo.service;

import com.example.demo.entity.User;
import com.example.demo.entity.Movie;
import com.example.demo.entity.UserList;
import com.example.demo.entity.ListType;
import com.example.demo.repository.UserListRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserListService {
    
    @Autowired
    private UserListRepository userListRepository;
    
    public UserList addToList(User user, Movie movie, ListType listType) {
        // Check if already exists
        if (userListRepository.existsByUserAndMovieAndListType(user, movie, listType)) {
            throw new RuntimeException("Movie already in " + listType.getDisplayName());
        }
        
        UserList userList = new UserList(user, movie, listType);
        return userListRepository.save(userList);
    }
    
    public void removeFromList(User user, Movie movie, ListType listType) {
        userListRepository.deleteByUserAndMovieAndListType(user, movie, listType);
    }
    
    public List<UserList> getUserList(User user, ListType listType) {
        return userListRepository.findByUserAndListType(user, listType);
    }
    
    public List<UserList> getWatchlist(User user) {
        return getUserList(user, ListType.WATCHLIST);
    }
    
    public List<UserList> getFavorites(User user) {
        return getUserList(user, ListType.FAVORITES);
    }
    
    public List<UserList> getWatched(User user) {
        return getUserList(user, ListType.WATCHED);
    }
    
    public List<UserList> getDownloaded(User user) {
        return getUserList(user, ListType.DOWNLOADED);
    }
    
    public boolean isInList(User user, Movie movie, ListType listType) {
        return userListRepository.existsByUserAndMovieAndListType(user, movie, listType);
    }
    
    public void toggleInList(User user, Movie movie, ListType listType) {
        if (isInList(user, movie, listType)) {
            removeFromList(user, movie, listType);
        } else {
            addToList(user, movie, listType);
        }
    }
}