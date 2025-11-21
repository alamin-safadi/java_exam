// File Name: EmployeeManager.java
import java.io.*;
import java.util.*;

public class EmployeeManager {

    public static void main(String[] args) {
        if (args.length != 1) {
            showUsage();
            return;
        }

        String arg = args[0];

        switch (arg.charAt(0)) {
            case 'l':
                if (arg.length() == 1) listEmployees();
                else invalidArgument(arg);
                break;
            case 's':
                if (arg.length() == 1) randomEmployee();
                else invalidArgument(arg);
                break;
            case '+':
                addEmployee(arg.substring(1));
                break;
            case '?':
                searchEmployee(arg.substring(1));
                break;
            case 'c':
                if (arg.length() == 1) countEmployees();
                else invalidArgument(arg);
                break;
            case 'u':
                updateEmployee(arg.substring(1));
                break;
            case 'd':
                deleteEmployee(arg.substring(1));
                break;
            default:
                invalidArgument(arg);
        }
    }

    // --- Methods ---

    private static void listEmployees() {
        System.out.println("Loading data ...");
        try (BufferedReader reader = new BufferedReader(new FileReader("employees.txt"))) {
            String[] employees = reader.readLine().split(",");
            for (String emp : employees) System.out.println(emp.trim());
        } catch (Exception e) { System.out.println("Error reading file."); }
        System.out.println("Data Loaded.");
    }

    private static void randomEmployee() {
        System.out.println("Loading data ...");
        try (BufferedReader reader = new BufferedReader(new FileReader("employees.txt"))) {
            String[] employees = reader.readLine().split(",");
            Random rand = new Random();
            System.out.println(employees[rand.nextInt(employees.length)].trim());
        } catch (Exception e) { System.out.println("Error reading file."); }
        System.out.println("Data Loaded.");
    }

    private static void addEmployee(String name) {
        System.out.println("Loading data ...");
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("employees.txt", true))) {
            writer.write(", " + name);
            System.out.println("Added: " + name);
        } catch (Exception e) { System.out.println("Error writing file."); }
        System.out.println("Data Loaded.");
    }

    private static void searchEmployee(String name) {
        System.out.println("Loading data ...");
        try (BufferedReader reader = new BufferedReader(new FileReader("employees.txt"))) {
            List<String> employees = Arrays.asList(reader.readLine().split(","));
            if (employees.contains(name)) System.out.println("Employee '" + name + "' found!");
            else System.out.println("Employee '" + name + "' not found!");
        } catch (Exception e) { System.out.println("Error reading file."); }
        System.out.println("Data Loaded.");
    }

    private static void countEmployees() {
        System.out.println("Loading data ...");
        try (BufferedReader reader = new BufferedReader(new FileReader("employees.txt"))) {
            String[] employees = reader.readLine().split(",");
            System.out.println(employees.length + " employee(s) found.");
        } catch (Exception e) { System.out.println("Error reading file."); }
        System.out.println("Data Loaded.");
    }

    private static void updateEmployee(String name) {
        System.out.println("Loading data ...");
        try {
            BufferedReader reader = new BufferedReader(new FileReader("employees.txt"));
            String[] employees = reader.readLine().split(",");
            reader.close();

            for (int i = 0; i < employees.length; i++) {
                if (employees[i].trim().equals(name)) employees[i] = "Updated";
            }

            BufferedWriter writer = new BufferedWriter(new FileWriter("employees.txt"));
            writer.write(String.join(",", employees));
            writer.close();
        } catch (Exception e) { System.out.println("Error updating file."); }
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
        } catch (Exception e) { System.out.println("Error updating file."); }
        System.out.println("Data Deleted.");
    }

    // --- Error Handling Methods ---
    private static void invalidArgument(String arg) {
        System.out.println("Error: Invalid argument '" + arg + "'");
        showUsage();
    }

    private static void showUsage() {
        System.out.println("Usage:");
        System.out.println("  java EmployeeManager l         -> list all employees");
        System.out.println("  java EmployeeManager s         -> print a random employee");
        System.out.println("  java EmployeeManager +Name     -> add Name (example: +Rakib)");
        System.out.println("  java EmployeeManager ?Name     -> search Name (example: ?Alice)");
        System.out.println("  java EmployeeManager c         -> count employees");
        System.out.println("  java EmployeeManager uName     -> update Name to 'Updated' (example: uBob)");
        System.out.println("  java EmployeeManager dName     -> delete Name (example: dJane)");
    }
}
