package Exercise;

public class EmployeeChild extends Person{
	private int EmployeeID;
	private String Department;
	EmployeeChild(String name,int age,int EmployeeID,String Department){
		super(name,age);
		this.EmployeeID=EmployeeID;
		this.Department=Department;
	}
	void display() {
		System.out.println(name);
		System.out.println(age);
		System.out.println(EmployeeID);
		System.out.println(Department);
	}
}
