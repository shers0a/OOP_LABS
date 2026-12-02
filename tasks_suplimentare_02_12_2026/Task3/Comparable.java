package tasks_suplimentare_02_12_2026.Task3;

public interface Comparable<T extends Shape, G extends Shape>{
    default boolean compare( T first, G second ){
        return first.area() > second.area();
    }
}