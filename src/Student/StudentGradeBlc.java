package Student;

public class StudentGradeBlc 
{
	private StudentBlc studentBlc;
	private char studentgrade;
	
	
	
	public StudentGradeBlc(StudentBlc studentBlc, char studentgrade) {
		super();
		this.studentBlc = studentBlc;
		this.studentgrade = studentgrade;
	}



	public char getStudentgrade() {
		return studentgrade;
	}



	public void setStudentgrade(char studentgrade) {
		this.studentgrade = studentgrade;
	}



	public StudentBlc getStudentBlc() {
		return studentBlc;
	}



	public void setStudentBlc(StudentBlc studentBlc) {
		this.studentBlc = studentBlc;
	}



	@Override
	public String toString() {
		return "[The student "+studentBlc.getName()+" has "+getStudentgrade()+" grade]";
	}

}
