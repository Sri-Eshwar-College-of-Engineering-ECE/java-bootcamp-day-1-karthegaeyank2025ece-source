
public class Employee_Salary {
	int basicsalary;
	void calculate_salary() {
		int bonus=5000;
		int total=basicsalary+bonus;
		System.out.println("The total is:"+total);
	}
	public static void main(String[] args) {
		Employee_Salary e1=new Employee_Salary();
		e1.basicsalary=30000;
		e1.calculate_salary();
		
	}
	

}
