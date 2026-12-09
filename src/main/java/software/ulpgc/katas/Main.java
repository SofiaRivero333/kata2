package software.ulpgc.katas;

import software.ulpgc.katas.io.SummaryWriter;
import software.ulpgc.katas.io.UrlMovieReader;
import software.ulpgc.katas.model.Movie;
import software.ulpgc.katas.model.Rating;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URI;
import java.net.URL;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        try {
            URL url = URI.create(
                    "https://raw.githubusercontent.com/ibm-watson-data-lab/open-data/master/movies/movies.tsv"
            ).toURL();

            UrlMovieReader reader = new UrlMovieReader(url);
            MovieSummary calculator = new MovieSummary();
            SummaryWriter writer = new SummaryWriter();

            List<Movie> movies = reader.load();
            Map<Rating, Long> summary = calculator.calculate(movies);

            System.out.println("Desde URL:");
            writer.write(summary, System.out);

            try (InputStream input = new FileInputStream("movies.tsv")) {
                List<Movie> localMovies = reader.loadFrom(input);
                Map<Rating, Long> localSummary =
                        calculator.calculate(localMovies);

                System.out.println("\nDesde fichero:");
                writer.write(localSummary, System.out);

                try (OutputStream output =
                             new FileOutputStream("movies-summary.txt")) {
                    writer.write(localSummary, output);
                }
            }
        } catch (IOException | RuntimeException e) {
            System.err.println("Error: " + e.getMessage());
            System.exit(1);
        }
    }
}