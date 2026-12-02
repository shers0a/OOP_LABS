package tasks_suplimentare_02_12_2026.Task3;

public class Square extends Rectangle implements Scalable{
    private double length;

    public Square(double length){
        if( length <= 0 ){
            throw new IllegalArgumentException("side value is not valid for the square.");
        }
        super(length, length);

        this.length = length;
    }

    @Override
    public void scale(double factor){
        length = length * factor;
    }
}