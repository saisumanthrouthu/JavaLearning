package payrollSystem;

public class EmployeePayroll
{
	private int employeeId;
	private String employeeName;
	private double basicSalary;
	private double hRAPer;
	private double dAPer;
	

	public EmployeePayroll(int employeeId, String employeeName, double basicSalary, double hRAPer, double dAPer) 
	{
		super();
		this.employeeId = employeeId;
		this.employeeName = employeeName;
		this.basicSalary = basicSalary;
		this.hRAPer = hRAPer;
		this.dAPer = dAPer;
	}

	public double calculateGrossSalary()
	{
		return basicSalary + hRAPer + dAPer;
		
	}

}
