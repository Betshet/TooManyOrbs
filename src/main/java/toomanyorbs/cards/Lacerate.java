package toomanyorbs.cards;

import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.defect.ChannelAction;
import com.megacrit.cardcrawl.actions.defect.IncreaseMaxOrbAction;
import com.megacrit.cardcrawl.actions.utility.WaitAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.orbs.AbstractOrb;
import toomanyorbs.actions.CallAction;
import toomanyorbs.orbs.RAM;
import toomanyorbs.orbs.Sharp;
import toomanyorbs.util.CardStats;

public class Lacerate extends BaseCard {

    public static final String ID = makeID("Lacerate");

    private static final CardStats info = new CardStats(
            CardColor.BLUE, //The card color. If you're making your own character, it'll look something like this. Otherwise, it'll be CardColor.RED or similar for a basegame character color.
            CardType.ATTACK, //The type. ATTACK/SKILL/POWER/CURSE/STATUS
            CardRarity.COMMON, //Rarity. BASIC is for starting cards, then there's COMMON/UNCOMMON/RARE, and then SPECIAL and CURSE. SPECIAL is for cards you only get from events. Curse is for curses, except for special curses like Curse of the Bell and Necronomicurse.
            CardTarget.ENEMY, //The target. Single target is ENEMY, all enemies is ALL_ENEMY. Look at cards similar to what you want to see what to use.
            1 //The card's base cost. -1 is X cost, -2 is no cost for unplayable cards like curses, or Reflex.
    );

    private static final int DAMAGE = 3;
    private static final int UPG_DAMAGE = 3;


    public Lacerate() {
        super(ID, info);
        setDamage(DAMAGE,UPG_DAMAGE);
    }

    @Override
    public void use(AbstractPlayer player, AbstractMonster monster) {

        addToBot((new DamageAction(monster,new DamageInfo(player, this.damage, DamageInfo.DamageType.NORMAL))));
        addToBot(new WaitAction(.1F));
        AbstractOrb newOrb = new Sharp();
        addToBot(new ChannelAction(newOrb));
        addToBot(new WaitAction(.1F));
        addToBot(new CallAction(newOrb));
    }
}
