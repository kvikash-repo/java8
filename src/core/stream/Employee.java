package core.stream;

public class Employee {
    private Long eid;
    private String firstname;
    private String lastname;
    private String department;
    private Double salary;

    private Employee (){}

    public Employee(Long eid, String firstname, String lastname, String department, Double salary) {
        this.eid = eid;
        this.firstname = firstname;
        this.lastname = lastname;
        this.department = department;
        this.salary = salary;
    }

    public Long getEid() {
        return eid;
    }

    public void setEid(Long eid) {
        this.eid = eid;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "{"+ eid +
                ", " + firstname + '\'' +
                ", " + lastname + '\'' +
                ", " + department + '\'' +
                ", " + salary +
                '}';
    }
}


