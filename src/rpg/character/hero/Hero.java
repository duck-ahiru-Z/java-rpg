package rpg.character.hero;

import rpg.ScanCommand;
import rpg.character.AbstractCharacter;
import rpg.character.AbstractParty;
//AbstractCharacterを継承し、勇者固有の職業や行動を追加した
public class Hero extends AbstractCharacter {

	protected String job;

	public Hero(String name, int hp, int attack) {
		super(name, hp, attack);// 親クラスのコンストラクタで共通の変数を初期化する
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

	// 親クラスの抽象メソッドをオーバーライドし、勇者はキーボード入力で行動を決定する
	@Override
	protected void command(AbstractParty allies, AbstractParty enemies) {

		while (true) {

			System.out.println(getName() + "(" + job + ")の行動:1:戦う 2:逃げる");

			int choice = ScanCommand.scan();

			if (choice == 1) {
				attack(enemies);
				return;
			}

			if (choice == 2) {
				run();
				return;
			}

		}
	}
	// 死亡したキャラクターと逃走したキャラクターを攻撃対象から除外する
	@Override
	protected AbstractCharacter selectTarget(AbstractParty targets) {
		AbstractCharacter[] members = targets.getMembers();

		while (true) {
			System.out.println("対象は");

			boolean found = false;

			for (int i = 0; i < members.length; i++) {
				if (!members[i].isDead() && !members[i].isEscaped()) {
					System.out.println(i + ":" + members[i].getName());
					found = true;
				}
			}

			if (!found) {
				return null;
			}

			int n = ScanCommand.scan();

			if (n >= 0 && n < members.length && !members[n].isDead() && !members[n].isEscaped()) {
				return members[n];
			}
		}
	}

}
