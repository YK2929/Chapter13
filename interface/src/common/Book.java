package common;

// 本についての抽象クラス
public abstract class Book {
	
	/*
	 * 本のタイトルを取得する。
	 * @return 本のタイトル
	 */
	public abstract String getBookTitle();
	
	/*
	 * 本の章リストを取得する
	 * @return 章リストの一覧
	 */
	public abstract String[] getEpisodeList();
	
}
