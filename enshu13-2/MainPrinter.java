public class MainPrinter {
    public static void main(String[] args) {
        Print printer = new Print();

        printer.print();
        printer.print("Javaの勉強中");
        printer.print(100);
        printer.print("オーバーロード", 2);
    }
}
