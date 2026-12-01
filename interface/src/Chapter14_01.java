
import common.CookBook;

public class Chapter14_01 {
	public static void main(String[] args) {
		// ※この問題はcomonパッケージのCookBookクラスを完成させてから解いてください。
		// TODO: commonパッケージのCookBookクラスをインスタンス化してください。
		CookBook cookBook = new CookBook();

		// TODO: インスタンスから本のタイトルを取得して作成してください。
		System.out.println(cookBook.getBookTitle());

		// TODO: インスタンスから本の章リストを取得して出力してください。
		String[] episodes = cookBook.getEpisodeList();
		for (String episode : episodes){
			System.out.println(episode);
		}
	}
}
