package main;

public class Pokemon {
	private int dexNumber;
	private String name;
	private String type1;
	private String type2;
	private int hp;
	private int attack;
	private int def;
	private int spAtk;
	private int spDef;
	private int spd;
	
	public Pokemon(int dexNumber, String name, String type1, String type2, int hp, int attack, int def, int spAtk, int spDef, int spd) {
		this.dexNumber = dexNumber;
		this.name = name;
		this.type1 = type1;
		this.type2 = type2;
		this.hp = hp;
		this.attack = attack;
		this.def = def;
		this.spAtk = spAtk;
		this.spDef = spDef;
		this.spd = spd;
	}
		//getters
		public int getdexNumber() { return dexNumber; }
		public String getName() { return name; }
		public String getType1() { return type1; }
		public String getType2() { return type2; }
		public int getHp() { return hp; }
		public int getAttack() { return attack; }
		public int getDef() { return def; }
		public int getSpAtk() { return spAtk; }
		public int getSpDef() { return spDef; }
		public int getSpeed() { return spd; }
		
		@Override
		public String toString() {
			return String.format ("%d - %s [%s, %s] HP:%d ATK:%d DEF:%d SPA:%d SPD:%d SPD:%d", dexNumber, name, type1, type2, 
					hp, attack, def, spAtk, spDef, spd);
					
		}

}
