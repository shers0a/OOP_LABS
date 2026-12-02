package tasks_suplimentare_02_12_2026.Task3;

import static java.lang.Math.*;

public class Circle extends Shape implements Scalable{
    private double radius;

    public Circle(double radius){
        super();

        if( radius <= 0 ){
            throw new IllegalArgumentException("radius value is not valid.");
        }

        this.radius = radius;
    }

    @Override
    public double area(){
        return PI * radius * radius;
    }

    @Override
    public double perimeter(){
        return 2 * PI * radius;
    }

    @Override
    public void scale(double factor){
        radius = radius * factor;
    }
}