package EmployeeTaskAssignment;

import java.util.ArrayList;

public class EmployeeDetails{
	int empId;
	String ename;
	double esal;
	String designation;
	
	ArrayList<String> tasks = new ArrayList<>();
	
	public EmployeeDetails(int empId, String ename, double esal, String designation) {
		super();
		this.empId = empId;
		this.ename = ename;
		this.esal = esal;
		this.designation = designation;
	}
	
	 public void addTask(String task) {
	        tasks.add(task);
	    }
	 
	    public ArrayList<String> getTasks() {
	        return tasks;
	    }

	public String toString() {
		return "EmployeeDetails [empId=" + empId + ", ename=" + ename + ", esal=" + esal + ", designation="
				+ designation + "]";
	}
	
	
}