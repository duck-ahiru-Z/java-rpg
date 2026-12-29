package rpg.character;

//勇者とモンスターのパーティで共通する処理をまとめた抽象クラス
//AbstractCharacter型の配列を使用することで、異なる種類のキャラクターを管理できる
public abstract class AbstractParty {

	// パーティに所属するキャラクターを配列で管理する
	private AbstractCharacter[] members;

	public AbstractParty(AbstractCharacter[] members) {
		this.members = members;
	}

	public AbstractCharacter[] getMembers() {
		return members;
	}

	public boolean isAllDead() {
		for (AbstractCharacter member : members) {
			if (!member.isDead()) {
				return false;
			}
		}
		return true;
	}

	protected abstract boolean isEscapeAll();

	//パーティーのメンバーを順番に行動させる
	public String turn(AbstractParty enemies) {
		for (AbstractCharacter member : members) {
			if (enemies.isAllDead()) {
				return "BEAT";
			}

			//死亡したキャラクターと逃げたキャラクターは行動しない
			if (member.isDead() || member.isEscaped()) {
				continue;
			}

			member.command(this, enemies);

			if (enemies.isAllDead()) {
				return "BEAT";
			}
			// 勇者とモンスターでは逃走条件が異なるため抽象メソッドにした
			if (isEscapeAll()) {
				return "ESCAPE";
			}
		}
		return "CONTINUE";
	}

}
