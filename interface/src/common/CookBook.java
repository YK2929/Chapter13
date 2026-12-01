package common;
	/*
	 * 以下の要件を満たしたクラスを作成してください。
	 * ・Bookクラスを継承する
	 * ・Bookクラスの抽象メソッドを実装する。
	 * 【実装内容】
	 * 本のタイトル : 料理の本
	 * 本の章リスト : 
	 *       ・人気メニュー
	 *       ・肉料理
	 *       ・魚料理
	 *       ・野菜
	 *       ・卵
	 */
public class CookBook extends Book {
	
	@Override 
	public String getBookTitle(){
		return "料理の本";
	}
	@Override 
	public String[] getEpisodeList(){
		String[] episodes = {
			"人気メニュー",
			"肉料理",
			"魚料理",
			"野菜",
			"卵"
		};
		return episodes;
	}

}
