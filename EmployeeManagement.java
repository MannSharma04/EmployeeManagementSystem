import java.util.*;
public class EmployeeManagement{
    ArrayList<Employee> Employees = new ArrayList<>();
    Scanner sc = new Scanner(System.in);
    public void addEmployee(){
        System.out.println("enter name");
        String Name = sc.nextLine();
        sc.nextLine();
        
        System.out.println("enter id");
        int Id = sc.nextInt();
        sc.nextLine();
        
        System.out.println("enter department");
        String Department = sc.nextLine();
        sc.nextLine();
        
        System.out.println("enter salary");
        int Salary = sc.nextInt();
        
         
        Employee e = new Employee(Name,Id,Department,Salary);
        Employees.add(e);

    }
    public void viewEmployees(){
        for(int i=0;i<Employees.size();i++){
            Employee E = Employees.get(i);
            System.out.println(E.getName()+ " " +E.getId()+ " " +E.getDepartment()+ " " +E.getSalary());
        }
    }
}