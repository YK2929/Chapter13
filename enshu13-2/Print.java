public class Print {
    public void print(){
        System.out.println("出力する内容がありません");
    }

    public void print(String text) {
        System.out.println("文字列" + text);
    }

    public void print(int number) {
        System.out.println("整数" + number);
    }

    public void print(String text, int count) {
        for (int i = 0; i < count; i ++) {
            System.out.println((i + 1) + "回目" + text);
        }
    }
}
