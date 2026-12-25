package abstractionandpolymorphism;

import java.util.Objects;

public class Circle implements IMoveable {
    double radius;
    Point centerPoint;

    public Circle(double radius, Point cePoint){
        this.radius=radius;
        centerPoint = cePoint;
    }

    public Circle(Point cePoint, double radius){
        this(radius, cePoint);
    }

    @Override
    public void moveDown(){
        centerPoint.moveDown();
    }
    @Override
    public void moveUp(){
        centerPoint.moveUp();

    }
    @Override
    public void moveLeft(){
        centerPoint.moveLeft();
    }
    @Override
    public void moveRight(){
        centerPoint.moveRight();
    }
    @Override
    public int hashCode() {
        return Objects.hash(centerPoint, radius);
    }

    @Override
    public String toString() {
        return "Circle[center=" + centerPoint + ", radius=" + radius + "]";
    }

    @Override
    public boolean equals(Object obj){
        Circle c = (Circle)obj;
        return this.centerPoint==c.centerPoint && this.radius==c.radius;
    }
}
