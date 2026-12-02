package tasks_suplimentare_02_12_2026.Task3;

public class Rectangle extends Shape{
    private final double length;
    private final double width;
    
    public Rectangle(double length, double width){
        super();

        if( length <= 0 || width <= 0 ){
            throw new IllegalArgumentException("length or width value is not valid.");
        }

        this.length = length;
        this.width = width;
    }

    @Override
    public double area(){
        return length * width;
    }

    @Override
    public double perimeter(){
        return 2 * length + 2 * width;
    }
}