
import common.MountainBike;

public class Chapter14_02 {
	public static void main(String[] args) {
		// ※この問題はcomonパッケージのMountainBikeクラスを完成させてから解いてください。
		// TODO: commonパッケージのMountainBikeクラスをインスタンス化してください。
		MountainBike mountainBike = new MountainBike();

		// TODO: マウンテンバイクは時速20キロ走ってください。
		//       「マウンテンバイクは時速20キロで走った」と表示されればOK。
		mountainBike.run(20);

		// TODO: マウンテンバイクは時速150キロ走ってください。
		//       「速度オーバーです」と表示されればOK。
		mountainBike.run(150);
	}
}
