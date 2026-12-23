package rpg.character;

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
	
	public int gotDamage (int damage) {
		if (hp - damage < 0) {
			damage = hp;
			hp =0;
		}else{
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
		if(this.isDead()){		
			System.out.println(name +"は倒れた");
		}
	}
	
	

}