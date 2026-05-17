package entity;

public class Department {
	private String deptName;
	private Employee[] employees;

	public Department() {
		deptName = "No Name";
		employees = new Employee[20];
	}

	public Department(String deptName, int size) {
		this.deptName = deptName;
		employees = new Employee[size];
	}

	public void setDeptName(String deptName) {
		this.deptName = deptName;
	}
	public String getDeptName() {
		return deptName;
	}

	public void insertEmployee(int eNo, Employee e) {
		if (eNo >= 0 && eNo < employees.length) {
			employees[eNo] = e;
		}
	}

	public void removeEmployee(int eNo) {
		if (eNo >= 0 && eNo < employees.length) {
			employees[eNo] = null;
		}
	}

	public Employee getEmployee(int eNo) {
		if (eNo >= 0 && eNo < employees.length) {
			return employees[eNo];
		}
		return null;
	}

	public void showDepartment() {
		System.out.println("=========== " + deptName + " ==============");
		double totalSalary = 0;
		for (int i = 0; i < employees.length; i++) {
			if (employees[i] != null) {
				totalSalary += employees[i].getSalary();
				employees[i].showEmployee();
				System.out.println("---------------------");
			}
		}
		System.out.println("---------------------");
		System.out.println("Total Salary Budget: " + totalSalary + " USD");
		System.out.println("---------------------\n\n");
	}

	public String getDeptAsString() {
		String data = "";
		data += "=========== " + deptName + " ==============\n";
		double totalSalary = 0;
		int empCount = 0;
		for (int i = 0; i < employees.length; i++) {
			if (employees[i] != null) {
				totalSalary += employees[i].getSalary();
				empCount++;
				data += employees[i].toString();
				data += "---------------------\n";
			}
		}
		data += "---------------------\n";
		data += "Total Salary Budget : " + totalSalary + " USD\n";
		data += "Total Employees     : " + empCount + "\n";
		data += "---------------------\n\n";
		return data;
	}
}
