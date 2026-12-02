package tasks_suplimentare_02_12_2026.Task3;

public abstract class Shape{
    protected Shape(){    
    }

    public abstract double area();
    public abstract double perimeter(); 

    public String description(){
        return "Name: " + this.getClass().getSimpleName() + 
                "\n" +"Area: " + this.area() +
                "\n" + "Perimeter: " + this.perimeter();
    }
}