package tasks_suplimentare_02_12_2026.Task2;

public class Persoana{
    private final String lastName;
    private final String firstName;
    private final String cnp;
    
    private final int age;
    private final int bornYear;

    public static int currentYear = 2026;

    protected Persoana(String lastName, String firstName, int bornYear, String cnp){
        if( lastName == null || lastName.isBlank() ){
            throw new IllegalArgumentException("Last name is not valid.");
        }

        if( firstName == null || firstName.isBlank() ){
            throw new IllegalArgumentException("First name is not valid.");
        }

        if( bornYear > currentYear ){
            throw new IllegalArgumentException("Born year is not valid.");
        }

        if( cnp == null || cnp.isBlank() ){
            throw new IllegalArgumentException("cnp is not valid.");
        }

        this.lastName = lastName;
        this.firstName = firstName;
        this.bornYear = bornYear;
        this.age = currentYear - bornYear;
        this.cnp = cnp;
    }
}