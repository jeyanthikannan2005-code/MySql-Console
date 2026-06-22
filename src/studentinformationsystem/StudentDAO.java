package studentinformationsystem;
import java.sql.*;
public class StudentDAO 
{
    String url ="jdbc:mysql://localhost:3306/school";
    String username = "root";
    String password = "jeya@2005";
    private Connection getConnection() throws Exception 
    {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(url,username,password);
    }
    public void insertStudent(Student s) 
    {
        String sql = "INSERT INTO student(name,email,course,fee) VALUES(?,?,?,?)";
        try 
        (
                Connection con = getConnection();
                PreparedStatement ps =con.prepareStatement(sql)
        ) 
        {

            ps.setString(1, s.getName());
            ps.setString(2, s.getEmail());
            ps.setString(3, s.getCourse());
            ps.setDouble(4, s.getFee());
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Student Inserted Successfully");
            }
        } 
        catch (Exception e) 
        {
            System.out.println(e.getMessage());
        }
    }
    public void viewStudents() 
    {
        String sql = "SELECT * FROM student";
        try 
        (
                Connection con = getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()
        ) 
        {
            while (rs.next()) 
            {
                System.out.println(rs.getInt("id") +" "+ rs.getString("name") +" "+ rs.getString("email") +" "+ rs.getString("course") +" "+ rs.getDouble("fee"));
            }

        } 
        catch (Exception e) 
        {
            System.out.println(e.getMessage());
        }
    }
    public void updateStudent(int id,String course,double fee) 
    {

        String sql = "UPDATE student SET course=?,fee=? WHERE id=?";

        try 
        (
                Connection con = getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) 
        {
            ps.setString(1, course);
            ps.setDouble(2, fee);
            ps.setInt(3, id);
            int rows = ps.executeUpdate();
            if (rows > 0) 
            {
                System.out.println("Student Updated");
            } else 
            {
                System.out.println("Student Not Found");
            }
        } 
        catch (Exception e) 
        {
            System.out.println(e.getMessage());
        }
    }
    public void deleteStudent(int id) 
    {
        String sql = "DELETE FROM student WHERE id=?";
        try 
        (
                Connection con = getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) 
        {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            if (rows > 0) 
            {
                System.out.println("Student Deleted");
            } else 
            {
                System.out.println("Student Not Found");
            }

        } 
        catch (Exception e) 
        {
            System.out.println(e.getMessage());
        }
    }
    public void searchStudent(String email) 
    {
        String sql = "SELECT * FROM student WHERE email=?";
        try 
        (
                Connection con = getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) 
        {
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) 
            {
                System.out.println(rs.getInt("id") +" "+ rs.getString("name") +" "+ rs.getString("email") +" "+ rs.getString("course") +" "+ rs.getDouble("fee"));
            } else 
            {
                System.out.println("Student Not Found");
            }
        } 
        catch (Exception e) 
        {
            System.out.println(e.getMessage());
        }
    }
}