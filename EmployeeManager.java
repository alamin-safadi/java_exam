// File Name: EmployeeManager.java
import java.io.*;
import java.util.*;

public class EmployeeManager {

    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Error: Invalid number of arguments.");
            System.out.println("Usage:");
            System.out.println("  java EmployeeManager l         -> list all employees");
            System.out.println("  java EmployeeManager s         -> print a random employee");
            System.out.println("  java EmployeeManager +Name     -> add Name (example: +Rakib)");
            System.out.println("  java EmployeeManager ?Name     -> search Name (example: ?Alice)");
            System.out.println("  java EmployeeManager c         -> count employees");
            System.out.println("  java EmployeeManager uName     -> update Name to 'Updated' (example: uBob)");
            System.out.println("  java EmployeeManager dName     -> delete Name (example: dJane)");
            return;
        }

        String arg = args[0];

        if (arg.equals("l")) {
            listEmployees();
        } else if (arg.equals("s")) {
            randomEmployee();
        } else if (arg.startsWith("+")) {
            addEmployee(arg.substring(1));
        } else if (arg.startsWith("?")) {
            searchEmployee(arg.substring(1));
        } else if (arg.equals("c")) {
            countEmployees();
        } else if (arg.startsWith("u")) {
            updateEmployee(arg.substring(1));
        } else if (arg.startsWith("d")) {
            deleteEmployee(arg.substring(1));
        } else {
            System.out.println("Error: Invalid argument.");
        }
    }

    // --- Methods ---

    private static void listEmployees() {
        System.out.println("Loading data ...");
        try (BufferedReader reader = new BufferedReader(new FileReader("employees.txt"))) {
            String line = reader.readLine();
            String[] employees = line.split(",");
            for (String emp : employees) {
                System.out.println(emp.trim());
            }
        } catch (Exception e) {
            System.out.println("Error reading file.");
        }
        System.out.println("Data Loaded.");
    }

    private static void randomEmployee() {
        System.out.println("Loading data ...");
        try (BufferedReader reader = new BufferedReader(new FileReader("employees.txt"))) {
            String line = reader.readLine();
            String[] employees = line.split(",");
            Random rand = new Random();
            int idx = rand.nextInt(employees.length);
            System.out.println(employees[idx].trim());
        } catch (Exception e) {
            System.out.println("Error reading file.");
        }
        System.out.println("Data Loaded.");
    }

    private static void addEmployee(String name) {
        System.out.println("Loading data ...");
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("employees.txt", true))) {
            writer.write(", " + name);
            System.out.println("Added: " + name);
        } catch (Exception e) {
            System.out.println("Error writing file.");
        }
        System.out.println("Data Loaded.");
    }

    private static void searchEmployee(String name) {
        System.out.println("Loading data ...");
        try (BufferedReader reader = new BufferedReader(new FileReader("employees.txt"))) {
            List<String> employees = Arrays.asList(reader.readLine().split(","));
            if (employees.contains(name)) {
                System.out.println("Employee '" + name + "' found!");
            } else {
                System.out.println("Employee '" + name + "' not found!");
            }
        } catch (Exception e) {
            System.out.println("Error reading file.");
        }
        System.out.println("Data Loaded.");
    }

    private static void countEmployees() {
        System.out.println("Loading data ...");
        try (BufferedReader reader = new BufferedReader(new FileReader("employees.txt"))) {
            String line = reader.readLine();
            char[] chars = line.toCharArray();
            boolean inWord = false;
            int count = 0;
            for (char c : chars) {
                if (c != ' ' && !inWord) {
                    count++;
                    inWord = true;
                } else if (c == ' ') {
                    inWord = false;
                }
            }
            System.out.println(count + " word(s) found, total chars: " + chars.length);
        } catch (Exception e) {
            System.out.println("Error reading file.");
        }
        System.out.println("Data Loaded.");
    }

    private static void updateEmployee(String name) {
        System.out.println("Loading data ...");
        try {
            BufferedReader reader = new BufferedReader(new FileReader("employees.txt"));
            String[] employees = reader.readLine().split(",");
            reader.close();

            for (int i = 0; i < employees.length; i++) {
                if (employees[i].trim().equals(name)) {
                    employees[i] = "Updated";
                }
            }

            BufferedWriter writer = new BufferedWriter(new FileWriter("employees.txt"));
            writer.write(String.join(",", employees));
            writer.close();

        } catch (Exception e) {
            System.out.println("Error updating file.");
        }
        System.out.println("Data Updated.");
    }

    private static void deleteEmployee(String name) {
        System.out.println("Loading data ...");
        try {
            BufferedReader reader = new BufferedReader(new FileReader("employees.txt"));
            List<String> employees = new ArrayList<>(Arrays.asList(reader.readLine().split(",")));
            reader.close();

            employees.removeIf(emp -> emp.trim().equals(name));

            BufferedWriter writer = new BufferedWriter(new FileWriter("employees.txt"));
            writer.write(String.join(",", employees));
            writer.close();

        } catch (Exception e) {
            System.out.println("Error updating file.");
        }
        System.out.println("Data Deleted.");
    }
}
