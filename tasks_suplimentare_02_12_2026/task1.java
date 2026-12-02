package tasks_suplimentare_02_12_2026;


public final class task1{
    private final String name;
    private final String prenume;
    private final int anNastere;
    private final String cnp;

    public static int anCurrent = 2026;

    public task1(String name, String prenume, int anNastere, String cnp){
        if( name == null || name.isBlank() ){
            throw new IllegalArgumentException("not a valid name");
        }

        if( prenume == null || prenume.isBlank() ){
            throw new IllegalArgumentException("not a valid first name");
        }

        if( anNastere > anCurrent ){
            throw new IllegalArgumentException("he/she/it was not born yet");
        }
        

        if( cnp == null || cnp.isBlank() || cnp.length() != 13 ){
            throw new IllegalArgumentException("not a valid cnp");
        }

        this.name = name;
        this.prenume = prenume;
        this.anNastere = anNastere;
        this.cnp  = cnp;
    }

    public int varsta(){
        return anCurrent - this.anNastere;
    }

    public String toString(){
        return "Last Name: " + this.name + "\n" +
                "First Name: " + this.prenume + "\n" +
                "Age: " + this.varsta() + "\n" +
                "CNP: " + this.cnp;
    }
}