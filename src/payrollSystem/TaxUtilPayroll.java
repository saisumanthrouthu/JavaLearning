package payrollSystem;

public class TaxUtilPayroll 
{
	public static double calculateTax(EmployeePayroll e)
	{
		double gross=e.calculateGrossSalary();
		return (gross>50000)?gross*0.2:gross*0.05;
	}
	
	public static double calculateTax(ManagerPayroll m)
	{
		double gross=m.calculateGrossSalary();
		return (gross>50000)?gross*0.2:gross*0.05;
	}
	
	public static double calculateTax(TrainerPayroll t)
	{
		double gross=t.calculateGrossSalary();
		return (gross>50000)?gross*0.2:gross*0.05;
	}
	
	public static double calculateTax(SourcingPayroll s)
	{
		double gross=s.calculateGrossSalary();
		return (gross>50000)?gross*0.2:gross*0.05;
	}
	

}
