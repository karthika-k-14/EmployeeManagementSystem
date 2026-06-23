package in.kce.main;

import java.util.ArrayList;
import java.util.Scanner;

import in.kce.bean.Employee;
import in.kce.service.EmployeeService;

public class TestEmployee {
public static void main(String[] args) {
	//switch for menu
	System.out.println("Employee Management"
			+ "1. Store Employee"
			+ "2. Update Employee"
			+ "3. Fetch one Employee"
			+ "4. Fetch All Employee"
			+ "5. Delete Employee");
	int option=new Scanner(System.in).nextInt();
	switch (option) {
	case 1: {

	    Scanner sc = new Scanner(System.in);

	    System.out.println("Enter Employee Id:");
	    int empId = sc.nextInt();

	    System.out.println("Enter Employee Name:");
	    String empName = sc.next();

	    System.out.println("Enter Designation:");
	    String desig = sc.next();

	    EmployeeService employeeService = new EmployeeService();

	    boolean result = employeeService.saveEmployee(
	            empId,
	            empName,
	            desig);

	    if(result) {
	        System.out.println("Employee saved");
	    } else {
	        System.out.println("Employee not yet saved");
	    }

	    break;
	}
	case 2: {

	    Scanner sc = new Scanner(System.in);

	    System.out.println("Enter Employee Id:");
	    int empId = sc.nextInt();

	    System.out.println("Enter New Employee Name:");
	    String empName = sc.next();

	    EmployeeService employeeService = new EmployeeService();

	    boolean result = employeeService.updateEmployee(
	            empId,
	            empName);

	    if(result) {
	        System.out.println("Employee Updated Successfully");
	    } else {
	        System.out.println("Employee Not Updated");
	    }

	    break;
	}
	
	case 3: {

	    Scanner sc = new Scanner(System.in);

	    System.out.println("Enter Employee Id:");
	    int empId = sc.nextInt();

	    EmployeeService employeeService = new EmployeeService();

	    Employee emp = employeeService.getEmployee(empId);

	    if(emp != null) {
	        System.out.println("Employee Id : " + emp.getEmpId());
	        System.out.println("Employee Name : " + emp.getEmpName());
	        System.out.println("Designation : " + emp.getDesignation());
	    } else {
	        System.out.println("Employee Not Found");
	    }

	    break;
	}
	case 4: {

	    EmployeeService employeeService = new EmployeeService();

	    ArrayList<Employee> list = employeeService.getAllEmployees();

	    for(Employee emp : list) {

	        System.out.println("Employee Id : " + emp.getEmpId());
	        System.out.println("Employee Name : " + emp.getEmpName());
	        System.out.println("Designation : " + emp.getDesignation());

	        System.out.println("---------------------");
	    }

	    break;
	}
	case 5: {

	    Scanner sc = new Scanner(System.in);

	    System.out.println("Enter Employee Id:");
	    int empId = sc.nextInt();

	    EmployeeService employeeService = new EmployeeService();

	    boolean result = employeeService.deleteEmployee(empId);

	    if(result) {
	        System.out.println("Employee Deleted Successfully");
	    } else {
	        System.out.println("Employee Not Deleted");
	    }

	    break;
	}
	default:
		throw new IllegalArgumentException("Unexpected value: " + option);
	}
	
}
}
