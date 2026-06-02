
public class student {
	String name;
	int roll;
	void display() {
		String college ="Sri eshwar college of Engineering";
		System.out.println("name:"+name);
		System.out.println("roll:"+roll);
		System.out.println("college:"+college);
	}
	public static void main(String[] args) {
		student s1 = new student();
		s1.name="vijay";
		s1.roll=101;
		s1.display();
	}

}
