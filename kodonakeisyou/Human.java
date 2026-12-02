package kodonakeisyou;

public abstract class Human {
    private String name;

public Human(String name) {
    this.name = name;
}

public String getName(){
    return this.name;
}

//抽象メソッド
public abstract void greet();

}