package emspackage;
public class ContractEmployee extends Employee 
{
    private double workingHours;
    private double hourlyRate;
    public ContractEmployee(int employeeId,String employeeName,String department,String designation,double basicSalary,double workingHours,double hourlyRate) 
    {
        super(employeeId,employeeName,department,designation,basicSalary);
        this.workingHours=workingHours;
        this.hourlyRate=hourlyRate;
    }
    public double calculateSalary() 
    {
        return workingHours*hourlyRate;
    }
}
