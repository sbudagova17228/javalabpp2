package abstractionandpolymorphism;

public class Square extends Rectangle implements IResizable {
    double side;

    public Square(double side){
        super(side, side);
    }
    public Square(double side, String color, boolean filled){
        super(side,side,color,filled);
    }
    public void setSide(double side){
        this.side =side;
    }
    public double getSide(){
        return side;
    }
    @Override
    public void resize(int percent) {
        setSide(getSide() * (percent / 100.0));
    }
}
