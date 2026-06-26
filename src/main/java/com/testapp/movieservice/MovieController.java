package com.testapp.movieservice;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/movies")
public class MovieController {
	@Autowired
	private MovieRepo movieRepo;
	
	@GetMapping("/{id}")
	public Movie getMovie(@PathVariable Integer id) {
		Optional<Movie> movie = movieRepo.findById(id);
		return movie.get();
	}
	
	@PostMapping()
	public Movie insertMovie(@RequestBody Movie movie) {
		movieRepo.save(movie);
		return movie;
	}
	
	

}
