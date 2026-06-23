package Exercise;
public class Employee {
	private int employeeId;
	private String employeeName;
	private String department;
	private int Salary;
	public Employee(int employeeId,String employeeName,String department,int Salary) {
		this.employeeId=employeeId;
		this.employeeName=employeeName;
		this.department=department;
		this.Salary=Salary;
	}
	public void displayEmployee() {
		System.out.println("Employee Id: "+employeeId);
		System.out.println("Employee Name: "+employeeName);
		System.out.println("Department: "+department);
		System.out.println("	Salary: "+Salary);
	}
	public static void main(String[] args) {
		Employee emp=new Employee(118,"Harshini","CSE",80000);
		emp.displayEmployee();
	}
}


