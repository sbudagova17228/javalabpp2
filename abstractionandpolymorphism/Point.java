package abstractionandpolymorphism;
import java.util.Objects;
//from hw2

public class Point implements IMoveable {
    private float x;
    private float y;


    public Point(){
        this.x=0;
        this.y=0;
    }

    public Point(float x, float y){
        this.x = x;
        this.y = y;
    }

    public Point(Point p) {
    this.x = p.x;
    this.y = p.y;
    }

    //setters - getters
    public void setX(float x){
        this.x=x;
    }
    public float getX(){
        return x;
    }

    public void setY(float y){
        this.y=y;
    }
    public float getY(){
        return y;
    }

    public void translate(float dX, float dY){
        this.x += dX;
        this.y += dY;
    }

    public float distance(Point p){
        float dx = this.x - p.x;
        float dy = this.y - p.y;
        return (float) Math.sqrt(dx*dx + dy*dy);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Point)) {
            return false;
        }
        Point p = (Point) obj;
        return Float.compare(x, p.x) == 0 && Float.compare(y, p.y) == 0;
    }

    @Override
    public int hashCode(){
        return Objects.hash(x,y);
    }

    @Override
    public String toString(){
        return "x=" + x+ " y="+y;
    }

    @Override
    public Point clone() throws CloneNotSupportedException{
        return (Point) super.clone();
    }
    @Override
    public void moveDown(){
        y--;
    }

    @Override
    public void moveUp(){
        y++;
    }
    @Override
    public void moveLeft(){
        x--;
    }
    
    @Override
    public void moveRight(){
        x++;
    }


}
