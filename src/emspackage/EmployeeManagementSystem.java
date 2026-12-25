package emspackage;
import java.util.Scanner;
public class EmployeeManagementSystem 
{
    public static void main(String[] args) 
    {
    	Scanner sc = new Scanner(System.in);
        Employee[] employees = new Employee[100];
        int count = 0, choice;
        do 
        {
            System.out.println("\n===== EMPLOYEE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee by ID");
            System.out.println("4. Update Employee Details");
            System.out.println("5. Delete Employee");
            System.out.println("6. Calculate Employee Salary");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            
            switch (choice) 
            {
                case 1: 
                {
                    if (count == employees.length) 
                    {
                        System.out.println("Employee storage is full.");
                        break;
                    }

                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    boolean duplicate = false;
                    for (int i = 0; i < count; i++) 
                    {
                        if (employees[i].getEmployeeId() == id) 
                        {
                            duplicate = true;
                            break;
                        }
                    }

                    if (duplicate) 
                    {
                        System.out.println("Employee ID already exists.");
                        break;
                    }

                    System.out.print("Enter Employee Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Department: ");
                    String department = sc.nextLine();
                    System.out.print("Enter Designation: ");
                    String designation = sc.nextLine();
                    System.out.print("Enter Basic Salary: ");
                    double basicSalary = sc.nextDouble();

                    System.out.println("Select Employee Type:");
                    System.out.println("1. Permanent");
                    System.out.println("2. Contract");
                    System.out.print("Enter type: ");
                    int type = sc.nextInt();

                    if (type == 1) 
                    {
                        employees[count] = new PermanentEmployee(id, name, department, designation, basicSalary);
                        count++;
                        System.out.println("Permanent Employee added successfully.");
                    } 
                    else if (type == 2) 
                    {
                        System.out.print("Enter Working Hours: ");
                        double workingHours = sc.nextDouble();
                        System.out.print("Enter Hourly Rate: ");
                        double hourlyRate = sc.nextDouble();

                        employees[count] = new ContractEmployee(id, name, department, designation,basicSalary, workingHours, hourlyRate);
                        count++;
                        System.out.println("Contract Employee added successfully.");
                    } 
                    else 
                    {
                        System.out.println("Invalid employee type.");
                    }
                    break;
                }
                case 2: 
                {
                    if (count == 0) 
                    {
                        System.out.println("No employee records found.");
                    } else 
                    {
                        System.out.println("\n===== EMPLOYEE DETAILS =====");
                        System.out.printf("%-10s %-18s %-15s %-18s %-15s %-12s%n","ID", "Name", "Department", "Designation", "Basic Salary", "Type");
                        
                        System.out.println("----------------------------------------------------------------------------------------------");

                        for (int i = 0; i < count; i++) 
                        {
                            String type;
                            if (employees[i] instanceof PermanentEmployee) 
                            {
                                type = "Permanent";
                            } 
                            else 
                            {
                                type = "Contract";
                            }
                            System.out.printf("%-10d %-18s %-15s %-18s %-15.2f %-12s%n",
                                    employees[i].getEmployeeId(),
                                    employees[i].getEmployeeName(),
                                    employees[i].getDepartment(),
                                    employees[i].getDesignation(),
                                    employees[i].getBasicSalary(),
                                    type);
                        }
                    }
                    break;
                }
                case 3: 
                {
                    System.out.print("Enter Employee ID to search: ");
                    int searchId = sc.nextInt();
                    boolean found = false;

                    for (int i = 0; i < count; i++) {
                        if (employees[i].getEmployeeId() == searchId) {
                            System.out.println("\nEmployee Found!");
                            System.out.println("Employee ID: " + employees[i].getEmployeeId());
                            System.out.println("Name: " + employees[i].getEmployeeName());
                            System.out.println("Department: " + employees[i].getDepartment());
                            System.out.println("Designation: " + employees[i].getDesignation());
                            System.out.println("Basic Salary: " + employees[i].getBasicSalary());
                            found = true;
                            break;
                        }
                    }
                    if (!found) 
                    {
                        System.out.println("Employee not found.");
                    }
                    break;
                }
                case 4: 
                {
                    System.out.print("Enter Employee ID to update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();
                    boolean found = false;

                    for (int i = 0; i < count; i++) {
                        if (employees[i].getEmployeeId() == updateId) {
                            System.out.println("\nEmployee Found!");
                            System.out.print("Enter New Name: ");
                            String newName = sc.nextLine();
                            System.out.print("Enter New Department: ");
                            String newDepartment = sc.nextLine();
                            System.out.print("Enter New Designation: ");
                            String newDesignation = sc.nextLine();

                            employees[i].setEmployeeName(newName);
                            employees[i].setDepartment(newDepartment);
                            employees[i].setDesignation(newDesignation);
                            System.out.println("Employee details updated successfully.");
                            found = true;
                            break;
                        }
                    }
                    if (!found) 
                    {
                        System.out.println("Employee not found.");
                    }
                    break;
                }
                case 5: 
                {
                    System.out.print("Enter Employee ID to delete: ");
                    int deleteId = sc.nextInt();
                    boolean found = false;

                    for (int i = 0; i < count; i++) 
                    {
                        if (employees[i].getEmployeeId() == deleteId) 
                        {
                            for (int j = i; j < count - 1; j++) 
                            {
                                employees[j] = employees[j + 1];
                            }

                            employees[count - 1] = null;
                            count--;
                            System.out.println("Employee deleted successfully.");
                            found = true;
                            break;
                        }
                    }
                    if (!found) 
                    {
                        System.out.println("Employee not found.");
                    }
                    break;
                }
                case 6: 
                {
                    System.out.print("Enter Employee ID to calculate salary: ");
                    int salaryId = sc.nextInt();
                    boolean found = false;

                    for (int i = 0; i < count; i++) 
                    {
                        if (employees[i].getEmployeeId() == salaryId) 
                        {
                            double salary = employees[i].calculateSalary();

                            System.out.println("\n===== SALARY DETAILS =====");
                            System.out.println("Employee ID: " + employees[i].getEmployeeId());
                            System.out.println("Employee Name: " + employees[i].getEmployeeName());
                            System.out.println("Calculated Salary: Rs. " + salary);
                            found = true;
                            break;
                        }
                    }
                    if (!found) 
                    {
                        System.out.println("Employee not found.");
                    }
                    break;
                }
                case 7:
                    System.out.println("Thank you for using Employee Management System!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 7);
        sc.close();
    }
}
