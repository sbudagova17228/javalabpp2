package abstractionandpolymorphism;

import java.util.Objects;

public class Rectangle extends Shape implements IResizable{
    double width = 1.0 ;
    double height = 1.0 ;
    public Rectangle(double width,double height){
        this.width = width;
        this.height=height;
    }
    public Rectangle(double width,double height, String color, boolean filled){
        super(color,filled);
    }
    public void setWidth(double width){
        this.width=width;
    }
    public void setHeight(double height){
        this.height=height;
    }

    public double getWidth(){
        return width;
    }
    public double getHeight(){
        return height;
    }

    @Override
    public double getPerimeter(){
        return 2*(width+height);
    }

    @Override
    public double getArea(){
        return width*height;
    }

    @Override
    public void resize(int percent) {
        width *= percent / 100.0;
        height *= percent / 100.0;
    }

    @Override
    public boolean equals(Object obj){
        if(this == obj){
            return true;
        }
        if(obj == null || !(obj instanceof Rectangle)){
            return false;
        }
        Rectangle rect = (Rectangle) obj;
        return this.width == rect.width && this.height == rect.height;

    }
    @Override
    public int hashCode() {
        return Objects.hash(width, height);
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    

}
