package kodonakeisyou;

public class Japanese extends Human implements Runner{
    
    public Japanese(String name){
        super(name);
    }
    @Override 
    public void greet(){
        System.out.println("こんにちは。私の名前は" + getName() + "です。");
    }
@Override 
public void run(){
    System.out.println(getName() + "は全力で走った");
}
}
