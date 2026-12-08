public class RectImpSquare implements ISquare {
    private final Rectangle rectangle;

    public RectImpSquare() {
        this.rectangle = new Rectangle();
    }

    public RectImpSquare(Rectangle rectangle) {
        this.rectangle = rectangle;
    }

    @Override
    public void setSide(double side) {
        // Un carré a une largeur et une hauteur égales au côté
        rectangle.setDimensions(side, side);
    }

    @Override
    public double perimeter() {
        return rectangle.getPerimeter();
    }

    @Override
    public double area() {
        return rectangle.getArea();
    }
}