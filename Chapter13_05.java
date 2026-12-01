import common.Hero;
import common.Slime;
public class Chapter13_05 {
	public static void main(String[] args) {
		//※この問題はPTra13_03、PTra13_04で作成したHero、Slimeクラスを使用して解いてください。
		// TODO HeroインスタンスとSlimeインスタンスを作成し、それぞれの名前に"勇者", "スライム"を設定してください
		Hero hero = new Hero(25,10,7);
		Slime slime = new Slime(10,5,2);

		hero.setName("勇者");
		slime.setName("スライム");
		/*
		 * TODO HeroとSlimeを、どちらかが体力０になるまで戦わせます
		 *
		 * 	●Heroの攻撃 -> ダメージ判定 -> Slimeの攻撃 -> ダメージ判定
		 * 上記を繰り返し行います
		 *
		 * 戦いが終了したら、勝利した方の出力を行ってください。「○○は■■との戦闘に勝利した」
		 */
		while(true){
			//heroの攻撃 -> slimeのダメージ
			if(slime.damage(hero.attack())){
				System.out.println(hero.getName() + slime.getName() + "との先頭に勝利した");
				break;
			}

			//Slimeの攻撃 -> Heroのダメージ
			if(hero.damage(slime.attack())){
				System.out.println(slime.getName() + "は" + hero.getName() + "との戦闘に勝利した");
				break;
			}
		}
	}

	
}
