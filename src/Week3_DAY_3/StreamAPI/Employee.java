package Week3_DAY_3.StreamAPI;

import java.sql.Array;
import java.util.ArrayList;

public class Employee {


    private  String ename;
    private int workingDays;
    private double salary;

    public Employee(String ename, double salary, int workingDays) {
        this.ename = ename;
        this.salary = salary;
        this.workingDays = workingDays;
    }

    public String getEname() {
        return ename;
    }

    public void setEname(String ename) {
        this.ename = ename;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public int getWorkingDays() {
        return workingDays;
    }

    public void setWorkingDays(int workingDays) {
        this.workingDays = workingDays;
    }

}
