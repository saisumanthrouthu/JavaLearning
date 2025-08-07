package Student;

public class CalculateStudentGrade 
{
	
	public static StudentGradeBlc calculategrade(StudentBlc studentBlc)
	{
		int marks=studentBlc.getMarks();
		char grade = 0;
		
		if(marks>90) 
		{
			grade = 'A';
		}
		else if(marks>=75) 
		{
			grade='B';
		}
		
		else if(marks>=60)
		{
			grade='C';
		}
		
		else if(marks<60)
		{
			grade='D';
		}
		
		return new StudentGradeBlc(studentBlc,grade);
		
	}

}
