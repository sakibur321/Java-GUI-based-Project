package file;

import java.io.*;
import java.util.Scanner;
import entity.*;

public class FileIO {

	public static void loadFromFile(Department departments[]) {
		try {
			
			File deptFile = new File("./file/Departments.txt");
			Scanner deptSc = new Scanner(deptFile);

			while (deptSc.hasNextLine()) {
				String line = deptSc.nextLine();
				String data[] = line.split(";");
				int deptNo   = Integer.parseInt(data[0]);
				String deptName = data[1];
				departments[deptNo] = new Department(deptName, 20);
			}
			deptSc.close();

			File empFile = new File("./file/Employees.txt");
			Scanner empSc = new Scanner(empFile);

			while (empSc.hasNextLine()) {
				String line = empSc.nextLine();
				String data[] = line.split(";");
				int deptNo  = Integer.parseInt(data[0]);
				int posNo   = Integer.parseInt(data[1]);
				String name = data[2];
				int empId   = Integer.parseInt(data[3]);
				String role = data[4];
				double salary = Double.parseDouble(data[5]);

				Employee e = new Employee(name, empId, role, salary);
				departments[deptNo].insertEmployee(posNo, e);
			}
			empSc.close();

		} catch (FileNotFoundException ex) {
			System.out.println("Cannot Find Department or Employee File.");
		}
	}

	public static void writeInFile(int deptNo, int posNo, Employee e) {
		try {
			File empFile = new File("./file/Employees.txt");
			FileWriter writer = new FileWriter(empFile, true);
			String line = deptNo + ";" + posNo + ";" +
						  e.getEmpName() + ";" + e.getEmpId() + ";" +
						  e.getRole() + ";" + e.getSalary() + "\n";
			writer.write(line);
			writer.flush();
			writer.close();
		} catch (IOException ex) {
			System.out.println("Cannot Write into the Employee File.");
		}
	}
}
