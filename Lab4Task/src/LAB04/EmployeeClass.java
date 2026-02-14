package LAB04;
class EmployeeClass {
    int Id;
    String Name;
    String Job;
    int Salary;

    EmployeeClass(int Id,String Name,String Job,int Salary){
        this.Id = Id;
        this.Name = Name;
        this.Job = Job;
        this.Salary = Salary;
    }
    EmployeeClass(EmployeeClass Emp){
        this.Id = Emp.Id;
        this.Name = Emp.Name;
        this.Job = Emp.Job;
        this.Salary = Emp.Salary;
    }
    void DisplayDetails(){
        System.out.println("The id of employee is:"+Id); //display the information employee 1
        System.out.println("The name of employee is:"+Name);
        System.out.println("The Job of employee is:"+Job);
        System.out.println("The Salary of employee is:"+Salary);

    }


    public static void main(String[] args) {
        EmployeeClass E1 = new EmployeeClass(25,"Nikhil","Game Develppment",500);
        EmployeeClass E2 = new EmployeeClass(E1);

        System.out.println("Details of Employee  E1 (original)");
        E1.DisplayDetails();

        System.out.println("Details of Employee E2 (Copied Constructor)");
        E2.DisplayDetails();

        E2.Salary = 50000;
        E2.Job = "Software Engineer";
        E2.Id = 26;

        System.out.println("Details of Employee E1 (After Updation)");
        E1.DisplayDetails();

        System.out.println("Details of Employee E2 (After Updation");
        E2.DisplayDetails();
    }

}
