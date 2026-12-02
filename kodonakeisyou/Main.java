package kodonakeisyou;

public class Main {
    public static void main(String[] args){
        Japanese jp = new Japanese("田中");
        American us = new American("John");

        jp.greet();
        jp.run();

        us.greet();
        us.run();
    }
}
