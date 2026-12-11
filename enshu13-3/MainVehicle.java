public class MainVehicle {
    public static void main(String[] args) {
        Vehicle car = new Car("トヨタ");
        Vehicle truck = new Truck("大型トラック",10.0);

        car.drive();
        car.stop();

        truck.drive();
        truck.stop();
    }
}
