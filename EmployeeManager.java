// File: EmployeeManager.java
import java.io.*;
import java.util.*;

public class EmployeeManager {

    public static void main(String[] args) {

        // Task #2: Ensure exactly one command-line argument is provided
        if (args == null || args.length != 1) {
            System.out.println("Error: Invalid number of arguments.");
            System.out.println("Usage:");
            System.out.println("  java EmployeeManager l         -> list all employees");
            System.out.println("  java EmployeeManager s         -> print a random employee");
            System.out.println("  java EmployeeManager +Name     -> add Name (example: +Rakib)");
            System.out.println("  java EmployeeManager ?Name     -> search Name (example: ?Alice)");
            System.out.println("  java EmployeeManager c         -> count employees");
            System.out.println("  java EmployeeManager uName     -> update Name to 'Updated' (example: uBob)");
            System.out.println("  java EmployeeManager dName     -> delete Name (example: dJane)");
            return; // terminate early
        }

        String cmd = args[0];

        if (cmd.equals("l")) {
            System.out.println("Loading data ...");
            try (BufferedReader r = new BufferedReader(new InputStreamReader(new FileInputStream("employees.txt")))) {
                String line = r.readLine();
                if (line != null) {
                    String[] employees = line.split(",");
                    for (String emp : employees) {
                        System.out.println(emp.trim());
                    }
                } else {
                    System.out.println("(no data)");
                }
            } catch (Exception e) {
                System.out.println("Error reading file: " + e.getMessage());
            }
            System.out.println("Data Loaded.");

        } else if (cmd.equals("s")) {
            System.out.println("Loading data ...");
            try (BufferedReader r = new BufferedReader(new InputStreamReader(new FileInputStream("employees.txt")))) {
                String line = r.readLine();
                if (line != null) {
                    String[] employees = line.split(",");
                    Random rand = new Random();
                    int idx = rand.nextInt(employees.length);
                    System.out.println(employees[idx].trim());
                } else {
                    System.out.println("(no data)");
                }
            } catch (Exception e) {
                System.out.println("Error reading file: " + e.getMessage());
            }
            System.out.println("Data Loaded.");

        } else if (cmd.startsWith("+")) {
            System.out.println("Loading data ...");
            String nameToAdd = cmd.substring(1).trim();
            if (nameToAdd.isEmpty()) {
                System.out.println("No name provided to add.");
            } else {
                try (BufferedWriter w = new BufferedWriter(new FileWriter("employees.txt", true))) {
                    w.write(", " + nameToAdd);
                    System.out.println("Added: " + nameToAdd);
                } catch (Exception e) {
                    System.out.println("Error writing file: " + e.getMessage());
                }
            }
            System.out.println("Data Loaded.");

        } else if (cmd.startsWith("?")) {
            System.out.println("Loading data ...");
            String search = cmd.substring(1).trim();
            boolean found = false;
            if (!search.isEmpty()) {
                try (BufferedReader r = new BufferedReader(new InputStreamReader(new FileInputStream("employees.txt")))) {
                    String line = r.readLine();
                    if (line != null) {
                        String[] employees = line.split(",");
                        for (String emp : employees) {
                            if (emp.trim().equals(search)) {
                                System.out.println("Employee found!");
                                found = true;
                                break;
                            }
                        }
                    }
                } catch (Exception e) {
                    System.out.println("Error reading file: " + e.getMessage());
                }
            } else {
                System.out.println("No name provided to search.");
            }
            if (!found && !search.isEmpty()) {
                System.out.println("Employee not found!");
            }
            System.out.println("Data Loaded.");

        } else if (cmd.equals("c")) {
            System.out.println("Loading data ...");
            try (BufferedReader r = new BufferedReader(new InputStreamReader(new FileInputStream("employees.txt")))) {
                String line = r.readLine();
                if (line != null && !line.trim().isEmpty()) {
                    String[] employees = line.split(",");
                    System.out.println(employees.length + " employee(s) found.");
                } else {
                    System.out.println("0 employee(s) found.");
                }
            } catch (Exception e) {
                System.out.println("Error reading file: " + e.getMessage());
            }
            System.out.println("Data Loaded.");

        } else if (cmd.startsWith("u")) {
            System.out.println("Loading data ...");
            String target = cmd.substring(1).trim();
            if (target.isEmpty()) {
                System.out.println("No name provided to update.");
            } else {
                try (BufferedReader r = new BufferedReader(new InputStreamReader(new FileInputStream("employees.txt")))) {
                    String line = r.readLine();
                    if (line != null) {
                        String[] employees = line.split(",");
                        boolean updated = false;
                        for (int i = 0; i < employees.length; i++) {
                            if (employees[i].trim().equals(target)) {
                                employees[i] = "Updated";
                                updated = true;
                            }
                        }
                        if (updated) {
                            try (BufferedWriter w = new BufferedWriter(new FileWriter("employees.txt"))) {
                                w.write(String.join(",", employees));
                                System.out.println("Data Updated.");
                            }
                        } else {
                            System.out.println("Employee not found; nothing updated.");
                        }
                    } else {
                        System.out.println("File empty.");
                    }
                } catch (Exception e) {
                    System.out.println("Error updating file: " + e.getMessage());
                }
            }

        } else if (cmd.startsWith("d")) {
            System.out.println("Loading data ...");
            String target = cmd.substring(1).trim();
            if (target.isEmpty()) {
                System.out.println("No name provided to delete.");
            } else {
                try (BufferedReader r = new BufferedReader(new InputStreamReader(new FileInputStream("employees.txt")))) {
                    String line = r.readLine();
                    if (line != null) {
                        String[] employees = line.split(",");
                        List<String> list = new ArrayList<>();
                        for (String emp : employees) {
                            if (!emp.trim().equals(target)) {
                                list.add(emp.trim());
                            }
                        }
                        try (BufferedWriter w = new BufferedWriter(new FileWriter("employees.txt"))) {
                            w.write(String.join(", ", list));
                            System.out.println("Data Deleted.");
                        }
                    } else {
                        System.out.println("File empty.");
                    }
                } catch (Exception e) {
                    System.out.println("Error deleting from file: " + e.getMessage());
                }
            }

        } else {
            System.out.println("Invalid command.");
            System.out.println("Use one of: l, s, +Name, ?Name, c, uName, dName");
        }
    }
}
