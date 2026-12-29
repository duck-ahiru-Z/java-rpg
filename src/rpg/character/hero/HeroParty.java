package rpg.character.hero;

import rpg.character.AbstractCharacter;
import rpg.character.AbstractParty;

public class HeroParty extends AbstractParty {

	public HeroParty(AbstractCharacter[] heros) {
		super(heros);
		
	}

	public void rest() {
		for (AbstractCharacter member : getMembers()) {
			((Hero) member).rest();
			
		}
	}
}
