package tasks_suplimentare_02_12_2026.Task3;

import static java.lang.Math.*;

public class Triangle extends Shape{
    private final double sideA;
    private final double sideB;
    private final double sideC;

    public Triangle(double sideA, double sideB, double sideC ){
        if( sideA <= 0 || 
            sideB <= 0 || 
            sideC <= 0){
                throw new IllegalArgumentException("One of the sides has an" +  
                    " invalid value ( less or equal then 0)"
                );
            }

        if( !(checkIfTriangleExists(sideA, sideB, sideC)) ){
            throw new IllegalArgumentException("The triangle does not exist as per " +
                "invalid values of the sides"
            );
        }
        
        this.sideA = sideA;
        this.sideB = sideB;
        this.sideC = sideC;
    }

    private boolean checkIfTriangleExists(double sideA, double sideB, double sideC){
        double minSide = min(min(sideA, sideB), sideC);
        double maxSide = max(max(sideA, sideB), sideC);

        double middleSide = sideA + sideB + sideC - minSide - maxSide;

        return (minSide + middleSide >= maxSide);
    }

    @Override 
    public double perimeter(){
        return sideA + sideB + sideC;
    }

    @Override
    public double area(){
        double semiPerimeter = perimeter() / 2;
        
        return sqrt(semiPerimeter * (semiPerimeter - sideA) * (semiPerimeter - sideB) * (semiPerimeter - sideC));
    }
}