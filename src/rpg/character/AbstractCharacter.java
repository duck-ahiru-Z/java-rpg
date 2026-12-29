package rpg.character;

import java.util.Random;

//理解しているアピールが難しいのでコメントで書きます
//ファイル管理もしやすいのである程度細かく書いています
//勇者とモンスターに共通する変数や処理をまとめた抽象クラス
//HPなどはprivateにして、外部から直接変更できないようにした
public abstract class AbstractCharacter {

	private String name;
	private int hp;
	private int maxHp;
	protected int attack;
	protected boolean escaped;

	protected AbstractCharacter(String name, int hp, int attack) {
		setName(name);
		setHp(hp);
		setMaxHp(hp);
		setAttack(attack);
		this.escaped = false;
	}

	public String getName() {
		return name;
	}

	private void setName(String name) {
		this.name = name;
	}

	public int getHp() {
		return hp;
	}

	private void setHp(int hp) {
		this.hp = hp;
	}

	public int getMaxHp() {
		return maxHp;
	}

	private void setMaxHp(int maxHp) {
		this.maxHp = maxHp;
	}

	public int getAttack() {
		return attack;
	}

	private void setAttack(int attack) {
		this.attack = attack;
	}

	public boolean isEscaped() {
		return escaped;
	}

	public boolean isDead() {
		return hp <= 0;
	}

	public int gotDamage(int damage) {
		if (hp - damage < 0) {
			damage = hp;
			hp = 0;
		} else {
			hp = hp - damage;
		}
		return damage;
	}

	public int gotHeal(int heal) {
		if (this.hp + heal < this.maxHp) {
			this.hp += heal;
		} else {
			heal = this.maxHp - this.hp;
			hp = this.maxHp;
		}
		return heal;
	}

	public void actionStatus() {
		if (this.isDead()) {
			System.out.println(name + "は倒れた");
		}
	}

	//勇者とモンスターで行動の決め方が異なるため子クラスで実装する
	protected abstract void command(AbstractParty allies, AbstractParty enemies);

	protected abstract AbstractCharacter selectTarget(AbstractParty targets);

	//戦闘開始時に逃走状態を解除する
	public void init() {
		escaped = false;
	}

	//相手のパーティーから一人選んで攻撃する
	// 引数をAbstractParty型にすることで、相手の種類ごとに攻撃メソッドを作成する必要がなくなる
	public boolean attack(AbstractParty enemies) {
		AbstractCharacter target = selectTarget(enemies);

		if (target == null || target.isDead() || target.isEscaped()) {
			return false;
		}

		Random random = new Random();

		int power = random.nextInt(attack) + attack;

		int damage = target.gotDamage(power);

		System.out.println(name + "の攻撃" + target.getName() + "に" + damage + "のダメージ");

		target.actionStatus();

		return true;
	}
}