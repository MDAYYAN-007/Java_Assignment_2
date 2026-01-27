import service.MovieService;

public class Main {
    public static void main(String[] args) {

        MovieService service = new MovieService();
        service.loadAllData();

        // Checking if Data is Loaded
        service.printDataLoaded();
    }
}
