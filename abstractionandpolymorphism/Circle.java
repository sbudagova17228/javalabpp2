package abstractionandpolymorphism;

import java.util.Objects;

public class Circle extends Shape implements IMoveable, IResizable {
    double radius = 1.0;
    Point centerPoint;

    public Circle(double radius, Point cePoint){
        this.radius=radius;
        centerPoint = cePoint;
    }

    public Circle(Point cePoint, double radius){
        this(radius, cePoint);
    }
    public Circle(Point cePoint, double radius, String color, boolean filled){
        super(color,filled);
    }

    @Override
    public double getPerimeter(){
        return 2*Math.PI*radius;
    }
    @Override
    public double getArea(){
        return Math.PI*Math.PI*radius;
    }

    @Override
    public void resize(int percent){
        this.radius*=percent/100;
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
        if(this == obj){
            return true;
        }
        if(obj == null || !(obj instanceof Circle)){
            return false;
        }
        Circle c = (Circle)obj;
        return this.centerPoint==c.centerPoint && this.radius==c.radius;
    }
}
