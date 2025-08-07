package Student;

import java.util.Scanner; 
public class StudentGradecalculatorElc {

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Student Name: ");
		String name=sc.nextLine();
		
		System.out.println("Enter Student marks: ");
		int marks=sc.nextInt();
		
		StudentBlc  sai = new StudentBlc(name, marks);
		StudentGradeBlc grade=CalculateStudentGrade.calculategrade(sai);
		
		System.out.println(grade);
		sc.close();
		

	}

}
