package streams.gather;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Gatherer;
import java.util.stream.Gatherers;

import streams.gather.domain.Movie;
import streams.gather.domain.MovieGenre;

public class StreamGathererDemo {

    private static List<Movie> createSampleMovies() {
        return List.of(
                new Movie("The Godfather", MovieGenre.DRAMA, LocalDate.of(1972, 3, 24), 9.2, 175),
                new Movie("The Shawshank Redemption", MovieGenre.DRAMA, LocalDate.of(1994, 9, 23), 9.3, 142),
                new Movie("Pulp Fiction", MovieGenre.DRAMA, LocalDate.of(1994, 10, 14), 8.9, 154),
                new Movie("The Dark Knight", MovieGenre.ACTION, LocalDate.of(2008, 7, 18), 9.0, 152),
                new Movie("Schindler's List", MovieGenre.DRAMA, LocalDate.of(1993, 12, 15), 9.0, 195),
                new Movie("Forrest Gump", MovieGenre.DRAMA, LocalDate.of(1994, 7, 6), 8.8, 142),
                new Movie("Inception", MovieGenre.SCIENCE_FICTION, LocalDate.of(2010, 7, 16), 8.8, 148),
                new Movie("The Matrix", MovieGenre.SCIENCE_FICTION, LocalDate.of(1999, 3, 31), 8.7, 136),
                new Movie("Goodfellas", MovieGenre.DRAMA, LocalDate.of(1990, 9, 19), 8.7, 146),
                new Movie("Star Wars: A New Hope", MovieGenre.SCIENCE_FICTION, LocalDate.of(1977, 5, 25), 8.6, 121),
                new Movie("Casablanca", MovieGenre.ROMANCE, LocalDate.of(1942, 11, 26), 8.5, 102),
                new Movie("Citizen Kane", MovieGenre.DRAMA, LocalDate.of(1941, 5, 1), 8.3, 119)
        );
    }

    private static void demonstrateWindowFixed(List<Movie> movies) {
        IO.println("=========== Executing demonstrateWindowFixed() =============");
        movies
            .stream()
            .gather(Gatherers.windowFixed(3))
            .forEach(window -> {
                IO.println("Windows: ");
                window.forEach(movie ->{
                    IO.println(" - "+ movie.title() + " ("+movie.getReleaseYear()+")");
                });
            });
    }

    private static void demonstrateWindowSliding(List<Movie> movies) {
        IO.println("=========== Executing demonstrateWindowSliding() =============");
        movies
            .stream()
            .gather(Gatherers.windowSliding(4))
            .forEach(window -> {
                IO.println("Window : ");
                window.forEach(movie -> {
                    IO.println(" - "+ movie.title() + " ("+movie.getReleaseYear()+")");
                });
            });
    }

    private static void demonstateGatherFold(List<Movie> movies) {
        IO.println("=========== Executing demonstateGatherFold() =============");
        int totalDuration = movies
                                .stream()
                                .gather(Gatherers.fold(() -> 0, (total, movie) -> total + movie.duration()))
                                .findFirst()
                                .orElse(0);
        IO.println("Total duration of all movies is as follows : " + totalDuration);

        double avaerageRating = movies
                                    .stream()
                                    .gather(Gatherers.fold(() -> 0.0, (average, movie) -> average + movie.rating()))
                                    .findFirst()
                                    .orElse(0.0)/movies.size();
        System.out.printf("Average rating is as follows : %.2f\n", avaerageRating);  
                                    
    }

    private static void demonstateGatherScan(List<Movie> movies) {
        IO.println("=========== Executing demonstateGatherScan() =============");
        movies
            .stream()
            .gather(Gatherers.scan(() -> 0, (total, movie) -> total + movie.duration()))
            .forEach(runningTotal -> IO.println("Running total duration as : " + runningTotal));


        movies
            .stream()
            .gather(Gatherers.scan(() -> "", (acc, movie) -> acc.isEmpty()? movie.title() : acc+ ", " + movie.title()))
            .forEach(runningTotal -> IO.println("Running total duration as : " + runningTotal));    
    }

    private static void demonstateGatherMapConcurrent(List<Movie> movies) {
        IO.println("=========== Executing demonstateGatherMapConcurrent() =============");

        long startTime = System.currentTimeMillis();
        movies
            .stream()
            .map(movie -> {
                try {
                    Thread.sleep(100);
                } catch(Exception e) {
                    e.printStackTrace();
                }
                return Map.entry(movie.title(),  movie.genre() + " (" + movie.duration() + " min" + movie.rating() + "*)");
            }).forEach(movie -> System.out.println("Processed movie called : " + movie.getKey()));
        long endTime = System.currentTimeMillis();
        IO.println("Time take to process all movies sequentially is : " + (endTime-startTime) + "milli seconds");

        startTime = System.currentTimeMillis();
        movies
            .stream()
            .gather(Gatherers.mapConcurrent(3, movie -> {
                try {
                    Thread.sleep(100);
                } catch(Exception e) {
                    e.printStackTrace();
                }
                return Map.entry(movie.title(),  movie.genre() + " (" + movie.duration() + " min" + movie.rating() + "*)");
            })).forEach(movie -> System.out.println("Processed movie called : " + movie.getKey()));
        endTime = System.currentTimeMillis();
        IO.println("Time take to process all movies concurrently is : " + (endTime-startTime) + "milli seconds");  
    }

    private static void demonstateCustomGatherer(List<Movie> movies) {
        //Expectation is to print movie details whose rating is >=8.5
        IO.println("=========== Executing demonstateCustomGatherer() =============");
        IO.println("=== Results from stream map ======");
        movies
            .stream()
            .filter(movie -> movie.rating() >= 8.5)
            .map(movie -> {
                return Map.entry(movie.title(),  movie.genre() + " (" + movie.duration() + " min" + movie.rating() + "*)");
            }).forEach(movie -> System.out.println(movie.getKey() + " : " + movie.getValue()));

        
        IO.println("=== Results from gatherer ======");
        //Input is Movie, Intermediate state is Void, and output is String type
        Gatherer<Movie, Void, String> highRatedMoviesGatherer = Gatherer.of(
                                        Gatherer.Integrator.ofGreedy((state, movie, downStream) -> {
                                            if(movie.rating() >= 8.5) {
                                                downStream.push(movie.title() + " : " + movie.genre() + " (" + movie.duration() + " min" + movie.rating() + "*)");
                                            }
                                            return true;
                                        })); 
        movies.stream().gather(highRatedMoviesGatherer).forEach(summary -> System.out.println(summary));
    }  
    
    private static void demonstateCustomGathererV2(List<Movie> movies) {
        //Expectation is to group movies based on decade and sort them in asc order of decade
        IO.println("=========== Executing demonstateCustomGathererV2() =============");
        
        IO.println("=========== Using traditional grouping =============");
        Map<String, List<Movie>> mapGroupBy = movies
                                    .stream()
                                    .collect(Collectors.groupingBy((movie) -> {
                                        int decade = (movie.getReleaseYear()/10)*10;
                                        String decadeKey = decade + "s";
                                        return decadeKey;
                                    }));
        mapGroupBy
            .entrySet() 
            .stream()
            .sorted(Map.Entry.comparingByKey())
            .forEach(entry -> {
                System.out.println("Decade : "+entry.getKey()+"\n================");
                entry.getValue().forEach(element -> System.out.println(element));
                System.out.println("=======================================================================");
            });
        IO.println("\n\n\n\n\n");
        IO.println("=========== Using gather =============");
        //Input is Movie type, Intermediate State is Map of movies, and final result is Entry set
        Gatherer<Movie, Map<String, List<Movie>>, Map.Entry<String, List<Movie>>> moviesGroupByDecadeInSortedOrder = 
            Gatherer.ofSequential(
                HashMap::new, 
                (map, movie, downstream) ->{
                    int decade = (movie.getReleaseYear()/10)*10;
                    String decadeKey = decade + "s";
                    map.computeIfAbsent(decadeKey, k->new ArrayList<Movie>()).add(movie);
                    return true;
                },
                (map, downstream) ->{   
                    map.entrySet()
                            .stream()
                            .sorted(Map.Entry.comparingByKey())
                            .forEach(downstream::push);
                }
                );
        
        movies.stream().gather(moviesGroupByDecadeInSortedOrder).forEach(
            entry -> {
                System.out.println("Decade : "+entry.getKey()+"\n================");
                entry.getValue().forEach(element -> System.out.println(element));
                System.out.println("=======================================================================");
            }
        );

    }

    public static void main(String[] args) {
        List<Movie> movies = createSampleMovies();
        StreamGathererDemo.demonstrateWindowFixed(movies);
        StreamGathererDemo.demonstrateWindowSliding(movies);
        StreamGathererDemo.demonstateGatherFold(movies);
        StreamGathererDemo.demonstateGatherScan(movies);
        StreamGathererDemo.demonstateGatherMapConcurrent(movies);
        StreamGathererDemo.demonstateCustomGatherer(movies);
        StreamGathererDemo.demonstateCustomGathererV2(movies);
    }

}
