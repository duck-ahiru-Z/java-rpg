package rpg.character.hero;

import rpg.character.AbstractCharacter;


//理解しているアピールが難しいのでコメントで書きます
//ファイル管理もしやすいのである程度細かく書いています
//AbstractCharacterを継承して、勇者固有の職業や逃走、休息処理を追加した
public class Hero extends AbstractCharacter {

	protected String job;

	public Hero(String name, int hp, int attack) {
		//親クラスのコンストラクタを呼び出して共通の変数を初期化する
		super(name, hp, attack);
		this.job = "普通のヒーロー";
	}

	public String getJob() {
		return job;
	}

	public void run() {
		System.out.println(getName() + "は逃げ出した");
		this.escaped = true;
	}

	public void rest() {
		gotHeal(getMaxHp());
	}

}
