package tasks_suplimentare_02_12_2026.Task2;

public class Employee extends Persoana{
    private double baseSalary;
    
    public Employee( String lastName, String firstName, int bornYear, String cnp, double baseSalary ){
        super(lastName, firstName, bornYear, cnp);
        
        this.baseSalary = baseSalary;
    }

    double salary(){
        return baseSalary; 
    }
}