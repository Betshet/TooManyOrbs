package toomanyorbs.cards;

import com.megacrit.cardcrawl.actions.defect.ChannelAction;
import com.megacrit.cardcrawl.actions.unique.AddCardToDeckAction;
import com.megacrit.cardcrawl.cards.status.Dazed;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.orbs.AbstractOrb;
import com.megacrit.cardcrawl.powers.AbstractPower;
import com.megacrit.cardcrawl.powers.FocusPower;
import toomanyorbs.orbs.Circuit;
import toomanyorbs.orbs.Virus;
import toomanyorbs.util.CardStats;

public class Scan extends BaseCard {

    public static final String ID = makeID("Scan");

    private static final CardStats info = new CardStats(
            CardColor.BLUE, //The card color. If you're making your own character, it'll look something like this. Otherwise, it'll be CardColor.RED or similar for a basegame character color.
            CardType.SKILL, //The type. ATTACK/SKILL/POWER/CURSE/STATUS
            CardRarity.UNCOMMON, //Rarity. BASIC is for starting cards, then there's COMMON/UNCOMMON/RARE, and then SPECIAL and CURSE. SPECIAL is for cards you only get from events. Curse is for curses, except for special curses like Curse of the Bell and Necronomicurse.
            CardTarget.SELF, //The target. Single target is ENEMY, all enemies is ALL_ENEMY. Look at cards similar to what you want to see what to use.
            1 //The card's base cost. -1 is X cost, -2 is no cost for unplayable cards like curses, or Reflex.
    );

    //These will be used in the constructor. Technically you can just use the values directly,
    //but constants at the top of the file are easy to adjust.
    private static final int CHANNEL = 1;


    public Scan() {
        super(ID, info);

        setMagic(CHANNEL);
        setExhaust(true);
        setRandomOrbCard(true);
    }

    @Override
    public void use(AbstractPlayer player, AbstractMonster monster) {

        int count = 0;
        for (AbstractMonster mon : (Iterable<AbstractMonster>)(AbstractDungeon.getMonsters()).monsters) {
            if (!mon.isDeadOrEscaped())
                count++;
        }

        for (int i = 0; i < count * this.magicNumber; i++)
            addToBot(new ChannelAction(AbstractOrb.getRandomOrb(true)));
    }

    @Override
    public void applyPowers() {
        if(this.upgraded) {
            AbstractPower focus = AbstractDungeon.player.getPower(FocusPower.POWER_ID);
            if (focus != null) {
                this.magicNumber = CHANNEL + focus.amount;
            }

            isMagicNumberModified = magicNumber != baseMagicNumber;
        }
        super.applyPowers();
    }

}
