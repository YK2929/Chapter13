import common.Slime;
public class Chapter13_04 {

	/* TODO commonパッケージにCharacterクラスを継承した、Slimeクラスを作成してから解いてください。
	 * 	●HP, POWER, ENDURANCEはそれぞれ、（10, 5, 2）
	 */
	//※Slimeクラスに継承したCharacterクラスをよく読んでから解いてください。
	public static void main(String[] args) {
		// TODO Slimeクラスをインスタンス化してください
		Slime slime = new Slime(10,5,2);
		// TODO Slimeインスタンスのnameフィールドに スライム を設定して下さい
		slime.setName("スライム");
		// TODO Slimeインスタンスのキャラクター情報を表示してください
		System.out.println(slime.showParameter());
	}
}
