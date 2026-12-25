package emspackage;
public abstract class Employee 
{
    private int employeeId;
    private String employeeName;
    private String department;
    private String designation;
    private double basicSalary; 
    public Employee(int employeeId,String employeeName,String department,String designation,double basicSalary) 
    {
        this.employeeId =employeeId;
        this.employeeName =employeeName;
        this.department =department;
        this.designation =designation;
        this.basicSalary =basicSalary;
    }
    public int getEmployeeId() 
    {
        return employeeId;
    }
    public String getEmployeeName() 
    {
        return employeeName;
    }
    public String getDepartment() 
    {
        return department;
    }
    public String getDesignation() 
    {
        return designation;
    }
    public double getBasicSalary() 
    {
        return basicSalary;
    }
    public void setEmployeeName(String employeeName) 
    {
        this.employeeName = employeeName;
    }
    public void setDepartment(String department) {
        this.department = department;
    }

    public void setDesignation(String designation) 
    {
        this.designation = designation;
    }
    public void setBasicSalary(double basicSalary) 
    {
        this.basicSalary = basicSalary;
    }
    public abstract double calculateSalary();
}