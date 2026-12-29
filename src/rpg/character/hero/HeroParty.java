package rpg.character.hero;

import rpg.character.AbstractCharacter;
import rpg.character.AbstractParty;
//AbstractPartyを継承し、勇者のパーティに必要な処理を追加した
public class HeroParty extends AbstractParty {

	public HeroParty(AbstractCharacter[] heros) {
		super(heros);

	}
	
	// rest()はHeroクラスで定義しているため、Hero型にキャストして呼び出す
	public void rest() {
		for (AbstractCharacter member : getMembers()) {
			((Hero) member).rest();

		}
	}
	//全員の戦闘状態を初期化する
	public void init() {
		for (AbstractCharacter member : getMembers()) {
			member.init();
		}
	}
	//勇者一人分の状態を表示する
	private void printHeroStatus(Hero hero) {
		System.out.print(hero.getName() + "(" + hero.getJob() + "):");
		
		if (hero.isEscaped()) {
			System.out.print("逃走 ");
		}
		else if (hero.isDead()) {
			System.out.print("死亡 ");
		}
		else {
			System.out.print(hero.getHp() + " ");
		}
	}
	
	//パーティー全員の状態を表示する
	public void printPartyStatus() {
		for (AbstractCharacter member : getMembers()) {
			printHeroStatus((Hero) member);
			
		}
		System.out.println();
	}
	
	//戦える勇者が残っておらず、一人以上逃げていれば逃走成功
	@Override
	public boolean isEscapeAll() {
		boolean escaped = false;
		
		for (AbstractCharacter member : getMembers()) {
			
			if (member.isEscaped()) {
				escaped = true;
			}
			else if (!member.isDead()) {
				return false;
			}
		}
		
		return escaped;
	}
}
