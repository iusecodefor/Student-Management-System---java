package studentManagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class StudentDao {
//	insert student data
	Connection con = DBConnection.getConnection();
	public void AddStduent(Student s) {
		try {
			String insert = "INSERT INTO student_details(First_Name, Last_Name, Age, Email, phone_number, Address, TotalMarks) VALUES (?,?,?,?,?,?,?)";
			PreparedStatement st = con.prepareStatement(insert);
			st.setString(1, s.getFirst_Name());
			st.setString(2, s.getLast_Name());
			st.setInt(3, s.getAge());
			st.setString(4, s.getEmail());
			st.setString(5, s.getPhonenumber());
			st.setString(6, s.getAddress());
			st.setInt(7, s.getTotalMarks());
			st.execute();
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
	}
	
	//Update the student database.
	public void UpdateStudent(Student s) {
		try {
			String update = "Update student_details set First_Name = ?, Last_Name = ?, Age = ?, Email = ?, phone_number = ?, Address = ?, TotalMarks = ? where id =?";
			PreparedStatement ut = con.prepareStatement(update);
			ut.setString(1, s.getFirst_Name());
			ut.setString(2, s.getLast_Name());
			ut.setInt(3, s.getAge());
			ut.setString(4, s.getEmail());
			ut.setString(6, s.getPhonenumber());
			ut.setString(6, s.getAddress());
			ut.setInt(7, s.getTotalMarks());
			ut.setInt(8, s.getStudent_id());
			ut.execute();
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		
		}
	//Select(View) the table
	public List<Student> ViewStudent() {
		List<Student> list = new ArrayList<>();
		try {
			String view = "SELECT * FROM student_details";
			Statement st = con.createStatement();
			ResultSet rs = st.executeQuery(view);
			
			while(rs.next()) {
				Student s = new Student();
				s.setStudent_id(rs.getInt("Student_id"));
				s.setFirst_Name(rs.getString("First_Name"));
				s.setLast_Name(rs.getString("Last_Name"));
				s.setAge(rs.getInt("Age"));
				s.setEmail(rs.getString("Email"));
				s.setPhonenumber(rs.getString("phone_number"));
				s.setAddress(rs.getString("Address"));
				s.setTotalMarks(rs.getInt("TotalMarks"));
				list.add(s);
			}
				
			
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		return list;
		
	}
	//delete the record from the table
	public void DeleteStudent(int id) {
		String delete = "Delete from student_details Where id=?";
		try {
			PreparedStatement pt = con.prepareStatement(delete);
			pt.setInt(1, id);
			pt.executeQuery();
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
	}
	
	

}
