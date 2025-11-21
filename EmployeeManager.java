// File: EmployeeManager.java
import java.io.*;
import java.util.*;

public class EmployeeManager {

    public static void main(String[] args) {

        // Basic safety: check arguments so program doesn't crash (helpful)
        if (args.length == 0) {
            System.out.println("Error: No argument provided!");
            System.out.println("Usage: java EmployeeManager <command>");
            return;
        }

        String cmd = args[0];

        if (cmd.equals("l")) {
            System.out.println("Loading data ...");
            try {
                BufferedReader r = new BufferedReader(
                        new InputStreamReader(new FileInputStream("employees.txt")));
                String line = r.readLine();
                if (line != null) {
                    String[] employees = line.split(",");
                    for (String emp : employees) {
                        System.out.println(emp.trim());
                    }
                } else {
                    System.out.println("(no data)");
                }
                r.close();
            } catch (Exception e) {
                System.out.println("Error reading file: " + e.getMessage());
            }
            System.out.println("Data Loaded.");

        } else if (cmd.equals("s")) {
            System.out.println("Loading data ...");
            try {
                BufferedReader r = new BufferedReader(
                        new InputStreamReader(new FileInputStream("employees.txt")));
                String line = r.readLine();
                if (line != null) {
                    String[] employees = line.split(",");
                    Random rand = new Random();
                    int idx = rand.nextInt(employees.length);
                    System.out.println(employees[idx].trim());
                } else {
                    System.out.println("(no data)");
                }
                r.close();
            } catch (Exception e) {
                System.out.println("Error reading file: " + e.getMessage());
            }
            System.out.println("Data Loaded.");

        } else if (cmd.startsWith("+")) {
            System.out.println("Loading data ...");
            try {
                String nameToAdd = cmd.substring(1).trim();
                if (!nameToAdd.isEmpty()) {
                    BufferedWriter w = new BufferedWriter(
                            new FileWriter("employees.txt", true));
                    w.write(", " + nameToAdd);
                    w.close();
                    System.out.println("Added: " + nameToAdd);
                } else {
                    System.out.println("No name provided to add.");
                }
            } catch (Exception e) {
                System.out.println("Error writing file: " + e.getMessage());
            }
            System.out.println("Data Loaded.");

        } else if (cmd.startsWith("?")) {
            System.out.println("Loading data ...");
            try {
                BufferedReader r = new BufferedReader(
                        new InputStreamReader(new FileInputStream("employees.txt")));
                String line = r.readLine();
                boolean found = false;
                String search = cmd.substring(1).trim();
                if (line != null && !search.isEmpty()) {
                    String[] employees = line.split(",");
                    for (String emp : employees) {
                        if (emp.trim().equals(search)) {
                            System.out.println("Employee found!");
                            found = true;
                            break;
                        }
                    }
                }
                if (!found) {
                    System.out.println("Employee not found!");
                }
                r.close();
            } catch (Exception e) {
                System.out.println("Error reading file: " + e.getMessage());
            }
            System.out.println("Data Loaded.");

        } else if (cmd.equals("c")) {
            System.out.println("Loading data ...");
            try {
                BufferedReader r = new BufferedReader(
                        new InputStreamReader(new FileInputStream("employees.txt")));
                String line = r.readLine();
                if (line != null && !line.trim().isEmpty()) {
                    String[] employees = line.split(",");
                    System.out.println(employees.length + " employee(s) found.");
                } else {
                    System.out.println("0 employee(s) found.");
                }
                r.close();
            } catch (Exception e) {
                System.out.println("Error reading file: " + e.getMessage());
            }
            System.out.println("Data Loaded.");

        } else if (cmd.startsWith("u")) {
            System.out.println("Loading data ...");
            try {
                BufferedReader r = new BufferedReader(
                        new InputStreamReader(new FileInputStream("employees.txt")));
                String line = r.readLine();
                String target = cmd.substring(1).trim();
                if (line != null && !target.isEmpty()) {
                    String[] employees = line.split(",");
                    boolean updated = false;
                    for (int i = 0; i < employees.length; i++) {
                        if (employees[i].trim().equals(target)) {
                            employees[i] = "Updated";
                            updated = true;
                        }
                    }
                    if (updated) {
                        BufferedWriter w = new BufferedWriter(new FileWriter("employees.txt"));
                        w.write(String.join(",", employees));
                        w.close();
                        System.out.println("Data Updated.");
                    } else {
                        System.out.println("Employee not found; nothing updated.");
                    }
                } else {
                    System.out.println("No target provided or file empty.");
                }
                r.close();
            } catch (Exception e) {
                System.out.println("Error updating file: " + e.getMessage());
            }

        } else if (cmd.startsWith("d")) {
            System.out.println("Loading data ...");
            try {
                BufferedReader r = new BufferedReader(
                        new InputStreamReader(new FileInputStream("employees.txt")));
                String line = r.readLine();
                String target = cmd.substring(1).trim();
                if (line != null && !target.isEmpty()) {
                    String[] employees = line.split(",");
                    List<String> list = new ArrayList<>();
                    for (String emp : employees) {
                        if (!emp.trim().equals(target)) {
                            list.add(emp.trim());
                        }
                    }
                    BufferedWriter w = new BufferedWriter(new FileWriter("employees.txt"));
                    w.write(String.join(", ", list));
                    w.close();
                    System.out.println("Data Deleted.");
                } else {
                    System.out.println("No target provided or file empty.");
                }
                r.close();
            } catch (Exception e) {
                System.out.println("Error deleting from file: " + e.getMessage());
            }

        } else {
            System.out.println("Invalid command.");
            System.out.println("Commands: l, s, +Name, ?Name, c, uName, dName");
        }
    }
}
