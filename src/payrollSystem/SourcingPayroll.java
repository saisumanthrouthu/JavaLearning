package payrollSystem;

public class SourcingPayroll 
{
	private int SourceID;
	private String sourcaName;
	private double basicSalary;
	private double hRAPer;
	private double dAPer;
	private int enrollmentTarget;
	private int enrollmentReached;
	private double perkPerEnrollment;

	
	public SourcingPayroll(int sourceID, String sourcaName, double basicSalary, double hRAPer, double dAPer,
			int enrollmentTarget, int enrollmentReached, double perkPerEnrollment) {
		super();
		SourceID = sourceID;
		this.sourcaName = sourcaName;
		this.basicSalary = basicSalary;
		this.hRAPer = hRAPer;
		this.dAPer = dAPer;
		this.enrollmentTarget = enrollmentTarget;
		this.enrollmentReached = enrollmentReached;
		this.perkPerEnrollment = perkPerEnrollment;
	}





	public double calculateGrossSalary()
	{
		return basicSalary +hRAPer +dAPer +(((enrollmentReached/enrollmentTarget)*100)*perkPerEnrollment);
	}

}
