import common.Item;
import common.Slime;
import common.SuperHero;

public class Chapter13_06 {
	/*
	 * TODO commonパッケージにHeroクラスを継承した、SuperHeroクラスを作成してから解いてください。
	 * 	●HP, POWER, ENDURANCEはHeroと同じでそれぞれ、（25, 10, 7）
	 *
	 * フィールド
	 * 		Item item
	 * メソッド
	 * 		attackメソッドをオーバーライドし、
	 * 		powerフィールドの値に加えて、itemフィールドのadditionalDamage分を加算した値を返す
	 *
	 * 		itemフィールドのアクセサ
	 */
	public static void main(String[] args) {

		// TODO SuperHeroインスタンスとSlimeインスタンスを作成し、それぞれの名前に"勇者(装備あり)", "スライム"を設定してください
		SuperHero superHero = new SuperHero(25, 10, 7);
		Slime slime = new Slime(10, 5, 2);
		superHero.setName("勇者（装備あり）");
		slime.setName("スライム");

		// TODO Itemクラスのインスタンスを作成し、("こんぼう", 5）をコンストラクタの引数にしてください
		Item item = new Item("こんぼう",5);

		// TODO SuperHeroインスタンスのitemフィールドに作成したitemインスタンスをセットしてください
		superHero.setItem(item);
		
		// TODO SuperHeroインスタンスのattackメソッドを呼び出して、戻り値を出力してください
		// ※ 15と出力されれば正解
		System.out.println(superHero.attack());

		
	}
}
