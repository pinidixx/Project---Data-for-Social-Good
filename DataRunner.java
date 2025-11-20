import java.util.Scanner;

public class DataRunner {
    public static void main(String[] args) {

        // Put your actual text file names here
        String artistFile = "artist.txt";       // contains artist names
        String streamsFile = "streams.txt";     // contains numbers WITHOUT commas
        String titleFile = "title.txt";         // contains song titles
        String popularityFile = "popularity.txt"; // contains numbers WITHOUT commas

        // Create the UserStory object
        UserStory a = new UserStory(artistFile, streamsFile, titleFile, popularityFile);

        // Start the program
        a.startProgram();
    }
}
