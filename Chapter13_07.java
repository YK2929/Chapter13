import common.Item;
import common.Slime;
import common.SuperHero;

public class Chapter13_07 {
	public static void main(String[] args) {
		//※この問題はPTra13_03、PTra13_04で作成したHero、Slimeクラスを使用して解いてください。
		// TODO SuperHeroインスタンスとSlimeインスタンスを作成し、それぞれの名前に"勇者(装備あり)", "スライム"を設定してください
		SuperHero superHero = new SuperHero(25, 10, 7);
		Slime slime = new Slime(10, 5, 2);

		// TODO Itemクラスのインスタンスを作成し、("ロングソード", 20）をコンストラクタの引数にしてください
		Item item = new Item("ロングソード",20);
		superHero.setItem(item);
		/*
		 * TODO SuperHeroとSlimeを、どちらかが体力０になるまで戦わせます
		 *
		 * 	●SuperHeroの攻撃 -> ダメージ判定 -> Slimeの攻撃 -> ダメージ判定
		 * 上記を繰り返し行います
		 *
		 * 戦闘が終了したら、勝利した方の出力を行ってください。「○○は■■との戦闘に勝利した」
		 */
		while(true){
			//SuperHeroの攻撃 -> Slimeのダメージ判定
			if(slime.damage(superHero.attack())){
				System.out.println(superHero.getName() + "は" + slime.getName() + "との戦闘に勝利した" );
				break;

				}
				//Slimeの攻撃 -> SuperHeroのダメージ判定
				if(superHero.damage(slime.attack())){
					System.out.println(slime.getName() + "は" + superHero.getName() + "との戦闘に勝利した");
					break;
			}
		}

	}
}
