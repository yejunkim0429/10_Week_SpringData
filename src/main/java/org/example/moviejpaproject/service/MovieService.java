package org.example.moviejpaproject.service;

import org.example.moviejpaproject.entity.Movie;
import org.example.moviejpaproject.repository.MovieRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MovieService {
    private MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    public Movie createMovie(Movie movie) {
        movie.setId(null);
        return movieRepository.save(movie); // Q7. save()를 호출하면 새로운 데이터 등록과 기존 데이터 수정이 어떻게 처리되는가? 등록은 id를 null로 만들어서 jpa가 새 entity로 판단하고 insert 하고 db가 id를 자동으로 만들어준다. id가 있는 entity로 save를 부르면 수정으로 처리되는데 이 프로젝트의 수정은 save를 안 부르고 updateMovie에서 dirty checking으로 처리한다.
    }

    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    public Movie getMovie(Long id) {
        return movieRepository.findById(id).orElse(null);
    }
    @Transactional // Q8. @Transactional과 Dirty Checking은 어떤 관계가 있는가? - 트랜잭션 안에서 조회한 movie는 jpa가 처음 값을 기억하고 있다. 메서드가 끝나서 커밋될 때 바뀐 값이 있으면 jpa가 알아서 update를 날린다. 그래서 @Transactional이 있어야 save 없이도 수정이 db에 반영된다.
    public Movie updateMovie(Long id, Movie request) {
        Movie movie = getMovie(id);

        if (movie == null) {
            return null;
        }

        movie.setTitle(request.getTitle());
        movie.setDirector(request.getDirector());
        movie.setGenre(request.getGenre());
        movie.setRating(request.getRating());
        movie.setReleaseYear(request.getReleaseYear());

        return movie;
    }
    public boolean deleteMovie(Long id){
        Movie movie = getMovie(id);

        if(movie == null){
            return false;
        }

        movieRepository.deleteById(id);
        return true;
    }
    public List<Movie> getMoviesByGenre(String genre){
        return movieRepository.findByGenre(genre);
    }
    public List<Movie> getMoviesByDG(String director, String genre){
        return movieRepository.findByDirectorAndGenre(director, genre);
    }
    public List<Movie> getMoviesByMinRating(Double rating){
        return movieRepository.findByRatingGreaterThanEqualOrderByRatingDesc(rating);
    }
}