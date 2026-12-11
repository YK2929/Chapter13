public class Car implements Vehicle {
    private String model;

    public Car(String model){
        this.model = model;
    }

    @Override 
    public void drive(){
        System.out.println(model + "乗用車が走ります。");
    }

    @Override 
    public void stop() {
        System.out.println(model + "乗用車が止まります。");
    }
}
