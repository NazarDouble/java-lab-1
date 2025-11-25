import java.io.*;
import java.util.List;

public class SavePerson {

    public static void save(List<Person> people) {
        try (PrintWriter pw = new PrintWriter("people.txt")) {
            people.forEach(p -> pw.println(p.toFile()));
            System.out.println("Saved!");
        } catch (IOException e) {
            System.out.println("Error saving: " + e.getMessage());
        }
    }
}
