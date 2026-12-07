package th.ac.cdti.rottenpotatoes.domain;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

/** Stores a fixed list of movies and provides methods to search and sort them. */
public final class MovieCatalog {

  private final List<Movie> movies;

  /**
   * Creates a catalog from a copy of the supplied movie list.
   *
   * @param movies the movies to include
   */
  public MovieCatalog(List<Movie> movies) {
    this.movies = List.copyOf(movies);
  }

  /**
   * Returns movies with the given rating in title order.
   *
   * @param rating the rating to match
   * @return the matching movies in title order
   */
  public List<Movie> byRating(Rating rating) {
    return movies.stream()
            .filter(movie -> movie.rating() == rating)
            .sorted()
            .toList();
  }

  /**
   * Returns all movie titles in title order.
   *
   * @return the sorted movie titles
   */
  public List<String> titlesSorted() {
    return movies.stream()
            .sorted()
            .map(Movie::title)
            .toList();
  }

  /**
   * Returns up to the given number of movies, ordered by release date from newest to oldest.
   *
   * @param limit the maximum number of movies to return
   * @return the newest movies first
   */
  public List<Movie> newestFirst(int limit) {
    return movies.stream()
            .sorted(Comparator.comparing(Movie::releaseDate).reversed())
            .limit(limit)
            .toList();
  }

  /**
   * Finds the first movie whose title matches, ignoring case.
   *
   * @param title the title to search for
   * @return the first matching movie, or an empty optional if no movie matches
   */
  public Optional<Movie> findByTitle(String title) {
    return movies.stream()
            .filter(movie -> movie.title().equalsIgnoreCase(title))
            .findFirst();
  }
}