package Week3_DAY_5;

import java.io.Serializable;

public class Account implements Serializable {


    private  int accountNo;
   static private String name;

    transient  private  double salary;

    public Account(int accountNo, String name, double salary) {
        this.accountNo = accountNo;
        this.name = name;
        this.salary = salary;
    }

    public int getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(int accountNo) {
        this.accountNo = accountNo;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Account{" +
                "accountNo=" + accountNo +
                ", name='" + name + '\'' +
                ", salary=" + salary +
                '}';
    }
}
