package Student;

public class StudentBlc 
{
	private String name;
	private int marks;
	
	
	public StudentBlc(String name, int marks) {
		super();
		this.name = name;
		this.marks = marks;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public int getMarks() {
		return marks;
	}


	public void setMarks(int marks) {
		this.marks = marks;
	}


	@Override
	public String toString() {
		return "StudentGrade [name=" + name + "]";
	}
	

}
