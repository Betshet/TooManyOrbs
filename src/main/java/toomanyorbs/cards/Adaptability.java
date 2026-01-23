package toomanyorbs.cards;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.defect.ChannelAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import toomanyorbs.orbs.Disease;
import toomanyorbs.orbs.RAM;
import toomanyorbs.orbs.Rot;
import toomanyorbs.util.CardStats;

public class Adaptability extends BaseCard {

    public static final String ID = makeID("Adaptability");

    private static final CardStats info = new CardStats(
            CardColor.BLUE, //The card color. If you're making your own character, it'll look something like this. Otherwise, it'll be CardColor.RED or similar for a basegame character color.
            CardType.ATTACK, //The type. ATTACK/SKILL/POWER/CURSE/STATUS
            CardRarity.COMMON, //Rarity. BASIC is for starting cards, then there's COMMON/UNCOMMON/RARE, and then SPECIAL and CURSE. SPECIAL is for cards you only get from events. Curse is for curses, except for special curses like Curse of the Bell and Necronomicurse.
            CardTarget.ENEMY, //The target. Single target is ENEMY, all enemies is ALL_ENEMY. Look at cards similar to what you want to see what to use.
            0 //The card's base cost. -1 is X cost, -2 is no cost for unplayable cards like curses, or Reflex.
    );

    //These will be used in the constructor. Technically you can just use the values directly,
    //but constants at the top of the file are easy to adjust.
    private static final int DAMAGE = 3;
    private static final int UPG_DAMAGE = 2;
    private static final int CHANNEL = 1;

    public Adaptability() {
        super(ID, info);

        setDamage(DAMAGE,UPG_DAMAGE);
        setMagic(CHANNEL);
    }

    @Override
    public void use(AbstractPlayer player, AbstractMonster monster) {

        addToBot(new DamageAction(
                monster,
                new DamageInfo(player, this.damage, DamageInfo.DamageType.NORMAL),
                AbstractGameAction.AttackEffect.SLASH_HORIZONTAL
        ));

        if (monster != null && monster.getIntentBaseDmg() >= 0)
        {
            addToBot(new ChannelAction(new Rot()));
        }
        else {
            addToBot(new ChannelAction(new Disease()));
        }
    }
}
