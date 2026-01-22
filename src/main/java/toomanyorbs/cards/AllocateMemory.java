package toomanyorbs.cards;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import toomanyorbs.powers.AllocatePower;
import toomanyorbs.util.CardStats;

public class AllocateMemory extends BaseCard {

    public static final String ID = makeID("AllocateMemory");

    private static final CardStats info = new CardStats(
            CardColor.BLUE, //The card color. If you're making your own character, it'll look something like this. Otherwise, it'll be CardColor.RED or similar for a basegame character color.
            CardType.POWER, //The type. ATTACK/SKILL/POWER/CURSE/STATUS
            CardRarity.UNCOMMON, //Rarity. BASIC is for starting cards, then there's COMMON/UNCOMMON/RARE, and then SPECIAL and CURSE. SPECIAL is for cards you only get from events. Curse is for curses, except for special curses like Curse of the Bell and Necronomicurse.
            CardTarget.NONE, //The target. Single target is ENEMY, all enemies is ALL_ENEMY. Look at cards similar to what you want to see what to use.
            1 //The card's base cost. -1 is X cost, -2 is no cost for unplayable cards like curses, or Reflex.
    );

    //These will be used in the constructor. Technically you can just use the values directly,
    //but constants at the top of the file are easy to adjust.
    private static final int RANDOMORBS = 1;
    private static final int UPG_RANDOMORBS = 1;

    public AllocateMemory() {
        super(ID, info);

        setMagic(RANDOMORBS,UPG_RANDOMORBS);
        setRandomOrbCard(true);
    }

    @Override
    public void use(AbstractPlayer player, AbstractMonster monster) {
        //addToBot(new DamageAction(monster, new DamageInfo(player, damage, DamageInfo.DamageType.NORMAL), AbstractGameAction.AttackEffect.SLASH_VERTICAL));
        addToBot(new ApplyPowerAction(player,player, new AllocatePower(player,this.magicNumber)));
    }
}
