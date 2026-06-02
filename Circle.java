
public class Circle {
	int radius;
	void area()
	{
		double pi=3.14;
		double area=pi*radius*radius;
		System.out.println("The area of circle is:"+area);
	}
	public static void main(String[] args)
	{
		Circle c=new Circle();
		c.radius=7;
		c.area();
	}

}
