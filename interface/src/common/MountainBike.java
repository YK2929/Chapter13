package common;
/*
 * TODO: 以下の要件を満たしたクラスを作成してください。
 * ・Bicycleインターフェースを実装する。
 * ・Bicycleインタフェースの抽象メソッドを実装する。
 * 【実装内容】
 *    走る： マウンテンバイクは時速xキロで走ったと表示する。(xは引数の値）
 *          ただし、引数の値が100を超えた場合は速度オーバーです と表示する。
 */
public class MountainBike implements Bicycle{
	@Override 
    public void run(int x){
        if (x > 100){
            System.out.println("速度オーバーです");
        } else {
            System.out.println("マウンテンバイクは時速" + x + "キロで走った");
        }
    }
}
