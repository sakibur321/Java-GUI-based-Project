package gui;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import entity.*;
import file.*;

public class CompanyManager extends JFrame implements ActionListener {

	Font font15 = new Font("Cambria", Font.BOLD, 15);
	Font font20 = new Font("Cambria", Font.BOLD, 20);
	Font font25 = new Font("Cambria", Font.BOLD, 25);

	
	JLabel title, deptSubTitle, empSubTitle;
	JLabel deptNoLabel, deptNameLabel;
	JTextField deptNoField, deptNameField;
	JButton deptAddBtn, deptUpdateBtn, deptRemoveBtn;

	
	JLabel empDeptNoLabel, empPositionNoLabel;
	JLabel empNameLabel, empIdLabel, empRoleLabel, empSalaryLabel;
	JTextField empDeptNoField, empPositionNoField;
	JTextField empNameField, empIdField, empRoleField, empSalaryField;
	JButton empAddBtn, empUpdateBtn, empRemoveBtn;

	
	JTextArea screen;

	
	Department departments[] = new Department[100];

	public CompanyManager() {
		super("IT Company Manager");
		this.setSize(850, 750);
		this.setLocationRelativeTo(null);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setLayout(null);

		this.setIconImage(new ImageIcon("./images/icon.png").getImage());

		
		FileIO.loadFromFile(departments);

		
		int x = 10, y = 10, w = 150, h = 30, vGap = h + 10;

		// Title
		title = createLabel("IT Company Manager", x, y, 2 * w + 20, h);

		deptSubTitle = createLabel("Create New Department", x, y += vGap, 2 * w, h);
		deptNoLabel   = createLabel("Dept No",   x, y += vGap, w, h);
		deptNoField   = createTextField("", x + w, y, w, h);
		deptNameLabel = createLabel("Dept Name", x, y += vGap, w, h);
		deptNameField = createTextField("", x + w, y, w, h);
        deptAddBtn = createButton("Create Department", x, y += vGap, 2 * w, h);
		deptAddBtn.setBackground(Color.GREEN);
		deptAddBtn.setForeground(Color.BLACK);
        deptUpdateBtn = createButton("Update", x, y += vGap, w - 5, h);
		deptRemoveBtn = createButton("Remove", x + w + 5, y, w - 5, h);
		deptRemoveBtn.setBackground(Color.RED);

		
		empSubTitle = createLabel("Hire Employee", x, y += vGap, w, h);
        empDeptNoLabel     = createLabel("Dept No",     x, y += vGap, w, h);
		empDeptNoField     = createTextField("", x + w, y, w, h);

		empPositionNoLabel = createLabel("Position No", x, y += vGap, w, h);
		empPositionNoField = createTextField("", x + w, y, w, h);
        empNameLabel = createLabel("Emp Name", x, y += vGap, w, h);
		empNameField = createTextField("", x + w, y, w, h);
        empIdLabel   = createLabel("Emp ID",   x, y += vGap, w, h);
		empIdField   = createTextField("", x + w, y, w, h);
        empRoleLabel = createLabel("Role",     x, y += vGap, w, h);
		empRoleField = createTextField("", x + w, y, w, h);
        empSalaryLabel = createLabel("Salary",  x, y += vGap, w, h);
		empSalaryField = createTextField("", x + w, y, w, h);

		empAddBtn = createButton("Hire and Assign Employee", x, y += vGap, 2*w, h);
		empAddBtn.setBackground(Color.GREEN);
		empAddBtn.setForeground(Color.BLACK);
        empUpdateBtn = createButton("Update", x, y += vGap, w - 5, h);
		empRemoveBtn = createButton("Remove", x + w + 5, y, w - 5, h);
		empRemoveBtn.setBackground(Color.RED);

		
		screen = new JTextArea();
		screen.setFont(font20);
		screen.setEditable(false);
		updateScreen();
		JScrollPane jsp = new JScrollPane(screen);
		jsp.setBounds(370, 50, 450, 560);
		this.add(jsp);

		
		JLabel background = new JLabel(new ImageIcon("./images/bg.png"));
		background.setBounds(0, 0, 850, 750);
		this.add(background);

		this.setVisible(true);
	}

	public JLabel createLabel(String text, int x, int y, int w, int h) {
		JLabel component = new JLabel(text);
		component.setBounds(x, y, w, h);
		component.setFont(font20);
		component.setOpaque(true);
		component.setBackground(Color.BLACK);
		component.setForeground(Color.WHITE);
		this.add(component);
		return component;
	}

	public JTextField createTextField(String text, int x, int y, int w, int h) {
		JTextField component = new JTextField(text);
		component.setBounds(x, y, w, h);
		component.setFont(font20);
		component.setBackground(Color.WHITE);
		component.setForeground(Color.BLACK);
		this.add(component);
		return component;
	}

	public JButton createButton(String text, int x, int y, int w, int h) {
		JButton component = new JButton(text);
		component.setBounds(x, y, w, h);
		component.setFont(font15);
		component.setBackground(Color.BLUE);
		component.setForeground(Color.WHITE);
		component.addActionListener(this);
		this.add(component);
		return component;
	}

	public void actionPerformed(ActionEvent e) {

		
		if (e.getSource() == deptAddBtn) {
			int deptNo = Integer.parseInt(deptNoField.getText());
			String deptName = deptNameField.getText();
			if (departments[deptNo] == null) {
				departments[deptNo] = new Department(deptName, 20);
				updateScreen();
			} else {
				JOptionPane.showMessageDialog(this, "Dept No Already Taken.");
			}
		}
		else if(e.getSource() == deptUpdateBtn){
			
		}
		else if(e.getSource() == deptRemoveBtn){
			
		}

		else if (e.getSource() == empAddBtn) {
			int deptNo = Integer.parseInt(empDeptNoField.getText());
			int positionNo = Integer.parseInt(empPositionNoField.getText());
			String name = empNameField.getText();
			int empId = Integer.parseInt(empIdField.getText());
			String role = empRoleField.getText();
			double salary = Double.parseDouble(empSalaryField.getText());
			
			Employee p = new Employee(name,empId,role,salary);
			departments[deptNo].insertEmployee(positionNo, p);
			FileIO.writeInFile(deptNo,positionNo,p);
			updateScreen();
		}
		else if(e.getSource() == empUpdateBtn){
			
		}
		else if(e.getSource() == empRemoveBtn){
			
		}
	}
	
	public void updateScreen() {
		String allDeptData = "";
		for (int i = 0; i < departments.length; i++) {
			if (departments[i] != null) {
				allDeptData += i + ". " + departments[i].getDeptAsString();
			}
		}
		screen.setText(allDeptData);
	}
}