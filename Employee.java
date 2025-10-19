class Employee
{
    private String Name;
    private int Id;
    private String Department;
    private int Salary;
    
    public Employee(String name,int id, String department,int salary){
        this.Name = name;
        this.Id = id;
        this.Department = department;
        this.Salary = salary;
    }
    public String getName(){
        return Name;
    }
    public void setName(String name){
        this.Name=name;
    }
    public int getId(){
        return Id;
    }
    public void setId(int id){
        this.Id=id;
    }
    public String getDepartment(){
        return Department;
    }
    public void setDepartment(String department){
        this.Department=department;
    }
    public int getSalary(){
        return Salary;
    }
    public void setSalary(int salary){
        this.Salary=salary;
    }
}
