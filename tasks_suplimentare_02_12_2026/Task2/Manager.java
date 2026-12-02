package tasks_suplimentare_02_12_2026.Task2;

public class Manager extends Employee{
    public Manager( String lastName, String firstName, int bornYear, String cnp, double baseSalary){
        super(lastName, firstName, bornYear, cnp, baseSalary);
    }

    double salary(){
        return super.salary() + 0.1 * super.salary();
    }
}