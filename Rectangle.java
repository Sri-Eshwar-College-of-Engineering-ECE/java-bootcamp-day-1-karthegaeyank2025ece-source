
public class Rectangle {
	int length;
	int breadth;
	void findArea() {
		int area=length*breadth;
		System.out.println("The area is:"+area);
	}
	public static void main(String[] args) {
		Rectangle r =new Rectangle();
		r.length=10;
		r.breadth=5;
		r.findArea();
		
	}

}
