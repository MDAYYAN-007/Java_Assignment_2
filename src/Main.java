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
            System.out.println("9. Exit Program");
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
                    String inp2 = sc.nextLine();
                    service.getMoviesByGenre(inp2);
                    break;
                case 4:
                    System.out.println("\nEnter director name to get movies");
                    String inp3 = sc.nextLine();
                    service.getMoviesByDirectorName(inp3);
                    break;
                case 5:
                    System.out.println("\nEnter a year to get movies in that year");
                    String inp4 = sc.nextLine();
                    service.getMoviesByReleaseYear(Integer.parseInt(inp4));
                    break;
                case 6:
                    System.out.println("\nEnter a range in format (YYYY - YYYY) to get movies in that range");
                    String inp5 = sc.nextLine();
                    service.getMoviesByReleaseYearRange(inp5);
                    break;
                case 7:
                    System.out.println("\nEnter movie title:");
                    String title = sc.nextLine();

                    System.out.println("Enter release year:");
                    int releaseYear = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Enter genre:");
                    String genre = sc.nextLine();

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

                    service.addNewMovie(title, releaseYear, genre, rating, duration, directorId, actorIds);
                    break;
                case 8:
                    System.out.println("Enter movie ID to change rating");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Enter the new rating(1.00-10.00)");
                    double newRating = sc.nextDouble();
                    sc.nextLine();

                    if (newRating < 0 || newRating > 10) {
                        System.out.println("Invalid rating...");
                        break;
                    }
                    service.updateMovieRating(id, newRating);
                    break;
                case 9:
                    isTrue = false;
                    System.out.println("Exiting program...");
                    break;

            }
        }
    }
}
