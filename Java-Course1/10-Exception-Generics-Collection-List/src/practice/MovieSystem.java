package practice;

public class MovieSystem {
    public static void main(String[] args) {
        MovieService movieService = new MovieService();
        movieService.start();
    }
}
