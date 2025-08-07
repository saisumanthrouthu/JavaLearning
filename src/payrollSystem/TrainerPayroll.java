package payrollSystem;

public class TrainerPayroll 
{
	private int trainerId;
	private String trainerName;
	private double basicSalary;
	private double hRAPer;
	private double dAPer;
	private int batchCount;
	private double perkPerBatch;
	
	
	public TrainerPayroll(int trainerId, String trainerName, double basicSalary, double hRAPer, double dAPer,
			int batchCount, double perkPerBatch) 
	{
		super();
		this.trainerId = trainerId;
		this.trainerName = trainerName;
		this.basicSalary = basicSalary;
		this.hRAPer = hRAPer;
		this.dAPer = dAPer;
		this.batchCount = batchCount;
		this.perkPerBatch = perkPerBatch;
	}
	
	public double calculateGrossSalary()
	{
		return basicSalary +hRAPer +dAPer +(batchCount * perkPerBatch);

	}
	
	
	

}
