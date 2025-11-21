import java.io.*;
import java.util.*;

public class EmployeeManager {

    public static void main(String[] args) {

        if (args.length == 0) {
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

        String command = args[0];

        if (command.equals("l")) {
            System.out.println("Loading data ...");
            String[] employees = readEmployees();
            for (String emp : employees) System.out.println(emp);
            System.out.println("Data Loaded.");
        } else if (command.equals("s")) {
            System.out.println("Loading data ...");
            String[] employees = readEmployees();
            Random rand = new Random();
            int idx = rand.nextInt(employees.length);
            System.out.println(employees[idx]);
            System.out.println("Data Loaded.");
        } else if (command.startsWith("+")) {
            System.out.println("Loading data ...");
            String name = command.substring(1);
            appendEmployee(name);
            System.out.println("Added: " + name);
            System.out.println("Data Loaded.");
        } else if (command.startsWith("?")) {
            System.out.println("Loading data ...");
            String name = command.substring(1);
            String[] employees = readEmployees();
            boolean found = Arrays.asList(employees).contains(name);
            if (found) System.out.println("Employee found!");
            else System.out.println("Employee not found!");
            System.out.println("Data Loaded.");
        } else if (command.equals("c")) {
            System.out.println("Loading data ...");
            String[] employees = readEmployees();
            System.out.println(employees.length + " employee(s) found");
            System.out.println("Data Loaded.");
        } else if (command.startsWith("u")) {
            System.out.println("Loading data ...");
            String name = command.substring(1);
            String[] employees = readEmployees();
            for (int i = 0; i < employees.length; i++) {
                if (employees[i].equals(name)) employees[i] = "Updated";
            }
            writeEmployees(employees);
            System.out.println("Data Updated.");
        } else if (command.startsWith("d")) {
            System.out.println("Loading data ...");
            String name = command.substring(1);
            List<String> list = new ArrayList<>(Arrays.asList(readEmployees()));
            list.remove(name);
            writeEmployees(list.toArray(new String[0]));
            System.out.println("Data Deleted.");
        }
    }

    // --- Methods ---

    public static String[] readEmployees() {
        try {
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(new FileInputStream(Constants.EMPLOYEES_FILE)));
            String line = reader.readLine();
            reader.close();
            return line.split(",");
        } catch (Exception ex) {
            System.out.println("Error reading file: " + ex.getMessage());
            return new String[0];
        }
    }

    public static void writeEmployees(String[] employees) {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(Constants.EMPLOYEES_FILE));
            writer.write(String.join(",", employees));
            writer.close();
        } catch (Exception ex) {
            System.out.println("Error writing file: " + ex.getMessage());
        }
    }

    public static void appendEmployee(String name) {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(Constants.EMPLOYEES_FILE, true));
            writer.write(", " + name);
            writer.close();
        } catch (Exception ex) {
            System.out.println("Error appending file: " + ex.getMessage());
        }
    }
}
