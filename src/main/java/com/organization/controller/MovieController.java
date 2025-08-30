package com.organization.controller;
import com.organization.entity.Movie;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;

@RestController
@RequestMapping("/movie")
public class MovieController {
    HashMap<Integer,Movie> movieDB = new HashMap<>();

    @GetMapping
    public ResponseEntity<List<Movie>> getAllMovie(){
        List<Movie> movies = new ArrayList<>(movieDB.values());
        if(movies.isEmpty())
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        return ResponseEntity.ok(movies);
    }

    @PostMapping
    public ResponseEntity<Movie> addMovie(@RequestBody Movie movie){
        movieDB.put(movie.getId(),movie);
        return ResponseEntity.ok(movie);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Movie>getMovieById(@PathVariable int id){
        if(!movieDB.containsKey(id))
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        return ResponseEntity.ok(movieDB.get(id));
    }

    @PutMapping("/{id}/{name}")
    public ResponseEntity<Movie> updateMovie(@PathVariable int id,@PathVariable String name){
        if(!movieDB.containsKey(id))
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        movieDB.get(id).setName(name);
        return ResponseEntity.ok(movieDB.get(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Movie>deleteMovie(@PathVariable int id){
        if(!movieDB.containsKey(id))
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        return ResponseEntity.status(HttpStatus.FOUND).body(movieDB.remove(id));
    }

    // URL : movie/filter?genre=action&year=2023
    @GetMapping("/filter")
    public ResponseEntity<List<Movie>>GetCustomMovie(@RequestParam String genre,@RequestParam int year){
        List<Movie>movies = new ArrayList<>();
        for(Movie ref : movieDB.values()){
            if(ref.getGenre().equalsIgnoreCase(genre)
                    && year == ref.getReleaseDate().getYear()){
                movies.add(ref);
            }
        }

        if(movies.isEmpty())
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        return ResponseEntity.ok(movies);
    }
}
