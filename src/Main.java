import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class Main {

    public static void main(String[] args) {
        String fileName = "employees.txt";

        Set<String> employees = new TreeSet<>(); // alphabetical order

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    employees.add(line);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return;
        }

        System.out.println("Employees count: " + employees.size());

        System.out.println("\n1) Standard loop (via toArray):");
        Object[] arr = employees.toArray();
        for (int i = 0; i < arr.length; i++) {
            System.out.println((i + 1) + ". " + arr[i]);
        }

        System.out.println("\n2) For-each loop:");
        int idx = 1;
        for (String emp : employees) {
            System.out.println(idx + ". " + emp);
            idx++;
        }

        System.out.println("\n3) Iterator:");
        Iterator<String> it = employees.iterator();
        int num = 1;
        while (it.hasNext()) {
            System.out.println(num + ". " + it.next());
            num++;
        }
    }
}