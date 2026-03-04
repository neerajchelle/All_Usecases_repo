package EmployeeTaskAssignment;
 
import java.util.*;
 
public class EmployeeManagement {
	
	private ArrayList<EmployeeDetails> emp = new ArrayList<>();
	
	public void create(int emId, String ename, double salary, String designation) {
		emp.add(new EmployeeDetails(emId, ename, salary, designation));
	}
	
	 public void addTask(int empId, String task) {
		 
	        for(EmployeeDetails e : emp) {
	 
	            if(e.empId == empId) {
	                e.addTask(task);
	            }
	        }
	    }
 
	public void fetchAll() {
		for(EmployeeDetails e : emp) {
			System.out.println(e);
			System.out.println("Tasks:");
			 for(String t : e.getTasks()) {
	                System.out.println(t);
	            }
	 
	            System.out.println("---------");
		}
	}
	
	public static void main(String args[]) {
		
		EmployeeManagement m = new EmployeeManagement();
		m.create(1, "Neeraj", 20000, "Developer");
		m.create(2, "suriya", 20000, "Developer");
		m.create(3, "Shanmugha", 20000, "Developer");
		
		m.addTask(1,"Login Module");
        m.addTask(1,"Fix Bug");
        m.addTask(2,"Testing");
        m.addTask(3,"Database Design");
		m.fetchAll();
		
	}
 
}
 
 