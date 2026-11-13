void main() {
    MovieClient movieClient = new MovieClient();
    
    try {
        IO.println(movieClient.getMovieById());
        IO.println(movieClient.getMovieByIdAsync().join());
        IO.println(movieClient.getAllMovies());
        IO.println(movieClient.getAllMoviesAsync().join());
    } catch (Exception e) {
        System.err.println(e);
    }
    
}