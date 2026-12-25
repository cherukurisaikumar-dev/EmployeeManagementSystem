package emspackage;
public class PermanentEmployee extends Employee 
{
    private double hra;
    private double da;
    public PermanentEmployee(int employeeId,String employeeName,String department,String designation,double basicSalary) 
    {
        super(employeeId,employeeName,department,designation,basicSalary);
        this.hra=basicSalary*0.20;
        this.da=basicSalary*0.10;
    }
    public double calculateSalary() 
    {
        return getBasicSalary()+hra+da;
    }
}