package payrollSystem;

public class ManagerPayroll 
{
	private int managerId;
	private String managerName;
	private double basicSalary;
	private double hRAPer;
	private double dAPer;
	private double projectAllowance;
	
	public ManagerPayroll(int managerId, String managerName, double basicSalary, double hRAPer, double dAPer,
			double projectAllowance)
	{
		super();
		this.managerId = managerId;
		this.managerName = managerName;
		this.basicSalary = basicSalary;
		this.hRAPer = hRAPer;
		this.dAPer = dAPer;
		this.projectAllowance = projectAllowance;
	}
	
	public double calculateGrossSalary()
	{
		 return basicSalary +hRAPer +dAPer + projectAllowance;
	}
	
	
	

}
