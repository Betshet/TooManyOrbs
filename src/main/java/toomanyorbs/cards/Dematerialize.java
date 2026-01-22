package toomanyorbs.cards;

import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.actions.common.MakeTempCardInDrawPileAction;
import com.megacrit.cardcrawl.actions.defect.ChannelAction;
import com.megacrit.cardcrawl.cards.status.Dazed;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import toomanyorbs.orbs.Circuit;
import toomanyorbs.orbs.Cloud;
import toomanyorbs.orbs.Virus;
import toomanyorbs.util.CardStats;

public class Dematerialize extends BaseCard {

    public static final String ID = makeID("Dematerialize");

    private static final int CHANNEL = 1;

    private static final CardStats info = new CardStats(
            CardColor.BLUE, //The card color. If you're making your own character, it'll look something like this. Otherwise, it'll be CardColor.RED or similar for a basegame character color.
            CardType.SKILL, //The type. ATTACK/SKILL/POWER/CURSE/STATUS
            CardRarity.RARE, //Rarity. BASIC is for starting cards, then there's COMMON/UNCOMMON/RARE, and then SPECIAL and CURSE. SPECIAL is for cards you only get from events. Curse is for curses, except for special curses like Curse of the Bell and Necronomicurse.
            CardTarget.SELF, //The target. Single target is ENEMY, all enemies is ALL_ENEMY. Look at cards similar to what you want to see what to use.
            3 //The card's base cost. -1 is X cost, -2 is no cost for unplayable cards like curses, or Reflex.
    );

    public Dematerialize() {
        super(ID, info);
        setMagic(CHANNEL);
        setExhaust(true);
        setCostUpgrade(2);
    }

    @Override
    public void use(AbstractPlayer player, AbstractMonster monster) {

        int handSize = player.hand.size() -1;
        if(handSize <= 0)
        {
            return;
        }
        for(int i = 0; i < handSize; i++)
        {
            addToBot(new ChannelAction(new Cloud()));
        }
        for(int i = 0; i < handSize; i++)
        {
            addToBot(new DrawCardAction(1));
        }
    }
}
