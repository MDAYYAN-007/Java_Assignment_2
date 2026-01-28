import service.MovieService;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        MovieService service = new MovieService();
        service.loadAllData();

        Scanner sc = new Scanner(System.in);

        // Checking if Data is Loaded
        service.printDataLoaded();
        boolean isTrue = true;

        while (isTrue) {
            System.out.println("\nChoose an option from below:");
            System.out.println("1. Get Movie By ID or Title");
            System.out.println("2. Get Top 10 rated Movies");
            System.out.println("3. Get Movies By Genre");
            System.out.println("4. Get Movies By Director Name");
            System.out.println("5. Get movies By Release Year");
            System.out.println("6. Get Movies By Year Range");
            System.out.println("7. Enter Movie Into The Dataset");
            System.out.println("8. Update Rating Of A Movie");
            System.out.println("9. Delete A Movie By ID");
            System.out.println("10. Sort Movies By Year and Display 15");
            System.out.println("11. Get Directors With Most Movies");
            System.out.println("12. Get Actor(s) WHo Worked In Many Movies");
            System.out.println("13. Get Movies Of Youngest Actor");
            System.out.println("14. Exit Program");
            System.out.println("Enter what you want to do: ");

            int input = sc.nextInt();
            sc.nextLine();

            switch (input) {
                case 1:
                    System.out.print("\nEnter movie ID or title: ");
                    String inp = sc.nextLine();
                    service.getMovieInfo(inp);
                    break;
                case 2:
                    service.getTopTenRatedMovies();
                    break;
                case 3:
                    System.out.println("\nEnter genre to get movies");
                    String genre = sc.nextLine();
                    service.getMoviesByGenre(genre);
                    break;
                case 4:
                    System.out.println("\nEnter director name to get movies");
                    String dirName = sc.nextLine();
                    service.getMoviesByDirectorName(dirName);
                    break;
                case 5:
                    System.out.println("\nEnter a year to get movies in that year");
                    String year = sc.nextLine();
                    service.getMoviesByReleaseYear(Integer.parseInt(year));
                    break;
                case 6:
                    System.out.println("\nEnter a range in format (YYYY - YYYY) to get movies in that range");
                    String yearRange = sc.nextLine();
                    service.getMoviesByReleaseYearRange(yearRange);
                    break;
                case 7:
                    System.out.println("\nEnter movie title:");
                    String title = sc.nextLine();

                    System.out.println("Enter release year:");
                    int releaseYear = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Enter genre:");
                    String movieGenre = sc.nextLine();

                    System.out.println("Enter rating:");
                    double rating = sc.nextDouble();
                    sc.nextLine();

                    System.out.println("Enter duration (in minutes):");
                    int duration = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Enter director ID:");
                    int directorId = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Enter actor IDs separated by comma (e.g. 12,45,78):");
                    String actorInput = sc.nextLine();

                    List<Integer> actorIds = new ArrayList<>();
                    for (String id : actorInput.split(",")) {
                        actorIds.add(Integer.parseInt(id.trim()));
                    }

                    service.addNewMovie(title, releaseYear, movieGenre, rating, duration, directorId, actorIds);
                    break;
                case 8:
                    System.out.println("Enter movie ID to change rating");
                    int movieId = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Enter the new rating(1.00-10.00)");
                    double newRating = sc.nextDouble();
                    sc.nextLine();

                    if (newRating < 0 || newRating > 10) {
                        System.out.println("Invalid rating...");
                        break;
                    }
                    service.updateMovieRating(movieId, newRating);
                    break;
                case 9:
                    System.out.println("Enter movie id to delete");
                    int id2 = sc.nextInt();
                    sc.nextLine();

                    service.deleteAMovie(id2);
                    break;
                case 10:
                    service.sortMoviesByYearAndDisplay15();
                    break;
                case 11:
                    service.getDirectorsWithMostMovies();
                    break;
                case 12:
                    service.getTopActorByMostMovies();
                    break;
                case 13:
                    service.getYoungestActorAndMovies();
                    break;
                case 14:
                    isTrue = false;
                    System.out.println("Exiting program...");
                    break;

            }
        }
    }
}
