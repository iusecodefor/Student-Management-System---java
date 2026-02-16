package studentManagement;

import java.sql.SQLException;
import java.sql.*;
import java.util.List;
import java.util.Scanner;
public class Main_Student {
	public static void main(String[] args) throws SQLException {
//		String table = "create table student_details(Student_id int primary key, First_Name varchar(100), Last_Name varchar(100), Age int, Email varchar(100), phone_number int, Address varchar(255), TotalMarks int);";
//		
//		PreparedStatement pt = DBConnection.getConnection().prepareStatement(table);
//		pt.execute();
				Student s = new Student();
				StudentDao da = new StudentDao();
//				da.AddStduent(s);
				
				Scanner scan = new Scanner(System.in);
				
				boolean cond = true;
				while(cond) {
					System.out.println("1. Add Student\n2. Update Studenet\n3. View Student\n4. Delete Student");
					
					int n = scan.nextInt();
					switch(n) {
					case 1:
						System.out.println("Add Student Data");
						System.out.print("First Name: ");
						String first_name = scan.next();
						s.setFirst_Name(first_name);
						System.out.print("Last Name: ");
						String last_name = scan.next();
						s.setLast_Name(last_name);
						System.out.print("Age: ");
						int age = scan.nextInt();
						s.setAge(age);
						System.out.print("Email");
						String email = scan.next();
						s.setEmail(email);
						System.out.print("Phone Number: ");
						String phone_number = scan.next();
						s.setPhonenumber(phone_number);
						scan.nextLine();
						System.out.print("Addresss: ");
						String address = scan.nextLine();
						s.setAddress(address);
						System.out.print("Total Marks: ");
						
						int totalMark = scan.nextInt();
						s.setTotalMarks(totalMark);
						da.AddStduent(s);
						break;
					case 2:
						System.out.println("Update Student Data");
						System.out.print("Student id: ");
						int id = scan.nextInt();
						s.setStudent_id(id);
						System.out.print("First Name: ");
						String first_name1 = scan.next();
						s.setFirst_Name(first_name1);
						System.out.print("Last Name: ");
						String last_name1 = scan.next();
						s.setLast_Name(last_name1);
						System.out.print("Age: ");
						int age1 = scan.nextInt();
						s.setAge(age1);
						System.out.print("Email");
						String email1 = scan.next();
						s.setEmail(email1);
						System.out.print("Phone Number: ");
						String phone_number1 = scan.next();
						s.setPhonenumber(phone_number1);
						scan.nextLine();
						System.out.print("Addresss: ");
						String address1 = scan.nextLine();
						s.setAddress(address1);
						System.out.print("Total Marks: ");

						int totalMark1 = scan.nextInt();
						s.setTotalMarks(totalMark1);
						da.UpdateStudent(s);
						break;
						
					case 3:
						System.out.println("View Student Table");
						List<Student> list = da.ViewStudent();
						for(Student s1: list) {
							System.out.println(s1.getStudent_id()+" "+s1.getFirst_Name()+" "+s1.getLast_Name()+" "+s1.getAge()+" "+s1.getEmail()+" "+s1.getPhonenumber()+" "+s1.getAddress()+" "+s1.getTotalMarks());
						}
						break;
					case 4:
						System.out.println("Delete record from table");
						System.out.print("Student id: ");
						int id2 = scan.nextInt();
						da.DeleteStudent(id2);
						break;
						
					}
				}
	}

}
