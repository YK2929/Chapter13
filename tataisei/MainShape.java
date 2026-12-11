public class MainShape {
    public static void main(String[] args){
        Shape circle = new Circle(5.0);
        Shape ractangle = new Ractangle(4.0, 6.0);

        System.out.println("円の面積：" + circle.area());
        System.out.println("長方形の面積：" + ractangle.area());
    }
}
