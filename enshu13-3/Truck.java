public class Truck implements Vehicle{
    private String model;
    private double maxLoad;

    public Truck(String model, double maxLoad){
        this.model = model;
        this.maxLoad = maxLoad;
    }

    @Override 
    public void drive() {
        System.out.println("トラックの積載量：" + maxLoad + "トン");
    }

    @Override 
    public void stop() {
        System.out.println(model + "トラックがブレーキをかけて止まります。");
    }
    
}
