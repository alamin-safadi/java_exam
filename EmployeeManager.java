
import java.io.*;
import java.util.*;

public class EmployeeManager {

    public static void main(String[] args) {

        
        if (args.length != 1) {
            System.out.println("Error: Please provide exactly one argument.");
            System.out.println("Commands:");
            System.out.println("   l          -> Load all employees");
            System.out.println("   s          -> Show random employee");
            System.out.println("   +Name      -> Add new employee");
            System.out.println("   ?Name      -> Search employee");
            System.out.println("   c          -> Count words and characters");
            System.out.println("   uName      -> Update employee to 'Updated'");
            System.out.println("   dName      -> Delete employee");
            return;
        }

        String command = args[0];

        // Command: l → Load all employees
        if (command.equals("l")) {
            System.out.println("Loading data ...");
            try {
                BufferedReader bufferedReader = new BufferedReader(
                        new InputStreamReader(new FileInputStream("employees.txt")));

                String dataLine = bufferedReader.readLine();
                String[] employees = dataLine.split(",");

                for (String employee : employees) {
                    System.out.println(employee.trim());
                }

            } catch (Exception e) {
                System.out.println("Error loading data.");
            }
            System.out.println("Data Loaded.");
        }

        // Command: s → Show random employee
        else if (command.equals("s")) {
            System.out.println("Loading data ...");
            try {
                BufferedReader bufferedReader = new BufferedReader(
                        new InputStreamReader(new FileInputStream("employees.txt")));

                String dataLine = bufferedReader.readLine();
                String[] employees = dataLine.split(",");

                Random random = new Random();
                int randomIndex = random.nextInt(employees.length);

                System.out.println("Random Employee: " + employees[randomIndex].trim());

            } catch (Exception e) {
                System.out.println("Error loading data.");
            }
            System.out.println("Data Loaded.");
        }

        // Command: +Name → Add new employee
        else if (command.startsWith("+")) {
            System.out.println("Loading data ...");
            try {
                BufferedWriter bufferedWriter = new BufferedWriter(
                        new FileWriter("employees.txt", true));

                String newEmployeeName = command.substring(1);
                bufferedWriter.write(", " + newEmployeeName);
                bufferedWriter.close();

            } catch (Exception e) {
                System.out.println("Error writing data.");
            }
            System.out.println("Data Loaded.");
        }

        // Command: ?Name → Search employee
        else if (command.startsWith("?")) {
            System.out.println("Loading data ...");
            try {
                BufferedReader bufferedReader = new BufferedReader(
                        new InputStreamReader(new FileInputStream("employees.txt")));

                String dataLine = bufferedReader.readLine();
                String[] employees = dataLine.split(",");

                String searchName = command.substring(1);
                boolean found = false;

                for (String employee : employees) {
                    if (employee.trim().equals(searchName)) {
                        System.out.println("Employee found!");
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    System.out.println("Employee not found.");
                }

            } catch (Exception e) {
                System.out.println("Error loading data.");
            }
            System.out.println("Data Loaded.");
        }

        // Command: c → Count words and characters
        else if (command.equals("c")) {
            System.out.println("Loading data ...");
            try {
                BufferedReader bufferedReader = new BufferedReader(
                        new InputStreamReader(new FileInputStream("employees.txt")));

                String dataLine = bufferedReader.readLine();
                char[] characters = dataLine.toCharArray();

                int wordCount = 1;
                for (char ch : characters) {
                    if (ch == ',') {
                        wordCount++;
                    }
                }

                System.out.println("Words: " + wordCount + ", Characters: " + characters.length);

            } catch (Exception e) {
                System.out.println("Error loading data.");
            }
            System.out.println("Data Loaded.");
        }

        // Command: uName → Update an employee
        else if (command.startsWith("u")) {
            System.out.println("Loading data ...");
            try {
                BufferedReader bufferedReader = new BufferedReader(
                        new InputStreamReader(new FileInputStream("employees.txt")));

                String dataLine = bufferedReader.readLine();
                String[] employees = dataLine.split(",");

                String updateName = command.substring(1);

                for (int i = 0; i < employees.length; i++) {
                    if (employees[i].trim().equals(updateName)) {
                        employees[i] = "Updated";
                    }
                }

                BufferedWriter bufferedWriter = new BufferedWriter(
                        new FileWriter("employees.txt"));

                bufferedWriter.write(String.join(",", employees));
                bufferedWriter.close();

            } catch (Exception e) {
                System.out.println("Error updating data.");
            }
            System.out.println("Data Updated.");
        }

        // Command: dName → Delete an employee
        else if (command.startsWith("d")) {
            System.out.println("Loading data ...");
            try {
                BufferedReader bufferedReader = new BufferedReader(
                        new InputStreamReader(new FileInputStream("employees.txt")));

                String dataLine = bufferedReader.readLine();
                String[] employees = dataLine.split(",");

                String deleteName = command.substring(1);

                List<String> employeeList = new ArrayList<>();

                for (String emp : employees) {
                    if (!emp.trim().equals(deleteName)) {
                        employeeList.add(emp.trim());
                    }
                }

                BufferedWriter bufferedWriter = new BufferedWriter(
                        new FileWriter("employees.txt"));

                bufferedWriter.write(String.join(",", employeeList));
                bufferedWriter.close();

            } catch (Exception e) {
                System.out.println("Error deleting data.");
            }
            System.out.println("Data Deleted.");
        }
    }
}
