package studentinformationsystem;
public class StudentService 
{
    StudentDAO dao = new StudentDAO();
    public void addStudent(Student s) 
    {
        dao.insertStudent(s);
    }
    public void displayStudents() 
    {
        dao.viewStudents();
    }
    public void updateStudent(int id, String course, double fee) 
    {
        dao.updateStudent(id, course, fee);
    }
    public void deleteStudent(int id) 
    {
        dao.deleteStudent(id);
    }
    public void searchStudent(String email) 
    {
        dao.searchStudent(email);
    }
}