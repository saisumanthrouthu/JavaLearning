package payrollSystem;

public class TaxCalculationElc {

	public static void main(String[] args) 
	{
		EmployeePayroll employee = new EmployeePayroll(101, "sai", 40000, 2000, 5000);
		ManagerPayroll manager = new ManagerPayroll(102, "Bhasker", 80000, 4000, 7000, 10000);
		TrainerPayroll trainer=new TrainerPayroll(103, "vamsi", 25000, 1000, 2500, 5, 5000);
		SourcingPayroll souring=new SourcingPayroll(104, "Sumanth", 30000, 2000, 3500, 10, 5, 10000);
		
		
		System.out.println("Employee: "+TaxUtilPayroll.calculateTax(employee));
		System.out.println("Employee Gross salary: "+employee.calculateGrossSalary());
		
		System.out.println("__________________________________________________________");
		System.out.println("Manager: "+TaxUtilPayroll.calculateTax(manager));
		System.out.println("Manager Gross Salary: "+manager.calculateGrossSalary());
		
		System.out.println("___________________________________________________________");
		System.out.println("Trainer: "+TaxUtilPayroll.calculateTax(trainer));
		System.out.println("Trainer Gross Salary: "+trainer.calculateGrossSalary());
		
		System.out.println("___________________________________________________________");
		System.out.println("souring: "+TaxUtilPayroll.calculateTax(souring));
		System.out.println("Souring Gross Salary: "+souring.calculateGrossSalary());
		
	}

}
