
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
            System.out.println("Loading data ...");
            try (BufferedReader r = new BufferedReader(new FileReader(Constants.FILE_PATH))) {
                for (String emp : r.readLine().split(",")) {
                    System.out.println(emp);
                }
            } catch (Exception e) {}
            System.out.println("Data Loaded.");
        } 
        else if (arg.equals("s")) {
            System.out.println("Loading data ...");
            try (BufferedReader r = new BufferedReader(new FileReader(Constants.FILE_PATH))) {
                String[] employees = r.readLine().split(",");
                System.out.println(employees[new Random().nextInt(employees.length)]);
            } catch (Exception e) {}
            System.out.println("Data Loaded.");
        } 
        else if (arg.contains("+")) {
            System.out.println("Loading data ...");
            try (BufferedWriter w = new BufferedWriter(new FileWriter(Constants.FILE_PATH, true))) {
                w.write(", " + arg.substring(1));
            } catch (Exception e) {}
            System.out.println("Data Loaded.");
        } 
        else if (arg.contains("?")) {
            System.out.println("Loading data ...");
            try (BufferedReader r = new BufferedReader(new FileReader(Constants.FILE_PATH))) {
                boolean found = Arrays.asList(r.readLine().split(",")).contains(arg.substring(1));
                if (found) System.out.println("Employee found!");
            } catch (Exception e) {}
            System.out.println("Data Loaded.");
        } 
        else if (arg.equals("c")) {
            System.out.println("Loading data ...");
            try (BufferedReader r = new BufferedReader(new FileReader(Constants.FILE_PATH))) {
                int count = r.readLine().split(",").length;
                System.out.println(count + " word(s) found");
            } catch (Exception e) {}
            System.out.println("Data Loaded.");
        } 
        else if (arg.contains("u")) {
            System.out.println("Loading data ...");
            try {
                List<String> list = new ArrayList<>(Arrays.asList(new BufferedReader(new FileReader(Constants.FILE_PATH)).readLine().split(",")));
                String n = arg.substring(1);
                for (int i = 0; i < list.size(); i++) {
                    if (list.get(i).equals(n)) list.set(i, "Updated");
                }
                try (BufferedWriter w = new BufferedWriter(new FileWriter(Constants.FILE_PATH))) {
                    w.write(String.join(",", list));
                }
            } catch (Exception e) {}
            System.out.println("Data Updated.");
        } 
        else if (arg.contains("d")) {
            System.out.println("Loading data ...");
            try {
                List<String> list = new ArrayList<>(Arrays.asList(new BufferedReader(new FileReader(Constants.FILE_PATH)).readLine().split(",")));
                list.remove(arg.substring(1));
                try (BufferedWriter w = new BufferedWriter(new FileWriter(Constants.FILE_PATH))) {
                    w.write(String.join(",", list));
                }
            } catch (Exception e) {}
            System.out.println("Data Deleted.");
        }
    }
}
