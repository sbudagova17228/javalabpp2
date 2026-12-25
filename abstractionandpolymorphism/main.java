package abstractionandpolymorphism;

public class main {
    public static void moveAll(IMoveable[] items, Direction direction) {
        if (items == null || direction == null) {
            return;
        }
        for (IMoveable item : items) {
            if (item == null) {
                continue;
            }
            switch (direction) {
                case UP -> item.moveUp();
                case DOWN -> item.moveDown();
                case LEFT -> item.moveLeft();
                case RIGHT -> item.moveRight();
            }
        }
    }

    public static void main(String[] args) {
        Point p = new Point(1, 2);
        p.moveUp();
        p.moveRight();
        System.out.println(p);

        Segment s = new Segment(new Point(0, 0), new Point(3, 4));
        s.moveLeft();
        s.moveDown();
        System.out.println(s);

        Circle c = new Circle(new Point(5, 5), 10.0);
        c.moveRight();
        c.moveUp();
        System.out.println(c);

        IMoveable[] objects = {
            new Point(0, 0),
            new Segment(new Point(1, 1), new Point(4, 2)),
            new Circle(new Point(-2, 3), 5.0),
            new Point(7, -1)
        };

        moveAll(objects, Direction.UP);
        moveAll(objects, Direction.LEFT);

        for (IMoveable obj : objects) {
            System.out.println(obj);
        }
    }
} 