import java.util.Arrays;
import java.util.Optional;

public class main {
    public static void main(String[] args) {
        String[] names = {"Alice", "Bob", "Charlie", "Diana", "Eve"};
        String targetName = "Charlie";

        Optional<String> found = Arrays.stream(names)
                .filter(name -> name.equalsIgnoreCase(targetName))
                .findFirst();

        if (found.isPresent()) {
            System.out.println("Found: " + found.get());
        } else {
            System.out.println(targetName + " was not found in the array.");
        }
    }
}
