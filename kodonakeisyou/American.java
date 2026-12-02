package kodonakeisyou;

public class American extends Human implements Runner{

    public American(String name){
        super(name);
    }
    @Override 
    public void greet(){
        System.out.println("Hello. My name is" + getName() + ".");
    }
    @Override 
    public void run(){
        System.out.println(getName() + "ran very fast");
    }
}
