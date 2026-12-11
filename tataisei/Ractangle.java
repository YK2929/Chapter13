public class Ractangle extends Shape {
    private double width;
    private double height;
    
    public Ractangle(double width, double height){
        this.width = width;
        this.height = height;
    }

    @Override 
    public double area() {
        return width * height;
    }
}
