package entity;

public class Employee {
	private String empName;
	private int empId;
	private String role;
	private double salary;

	public Employee() {
		System.out.println("E-Employee Created.");
	}

	public Employee(String empName, int empId, String role, double salary) {
		System.out.println("P-Employee Created.");
		setEmpName(empName);
		setEmpId(empId);
		setRole(role);
		setSalary(salary);
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public String getEmpName() {
		return empName;
	}

	public void setEmpId(int empId) {
		this.empId = empId;
	}
	public int getEmpId() {
		return empId;
	}

	public void setRole(String role) {
		this.role = role;
	}
	public String getRole() {
		return role;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}
	public double getSalary() {
		return salary;
	}

	public void showEmployee() {
		System.out.println("Employee Name : " + empName);
		System.out.println("Employee ID   : " + empId);
		System.out.println("Role          : " + role);
		System.out.println("Salary        : " + salary + " USD");
	}

	public String toString() {
		return "Employee Name : " + empName + "\n" +
			   "Employee ID   : " + empId   + "\n" +
			   "Role          : " + role    + "\n" +
			   "Salary        : " + salary  + " USD\n";
	}
}
