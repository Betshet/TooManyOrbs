package toomanyorbs.cards;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.actions.common.MakeTempCardInDrawPileAction;
import com.megacrit.cardcrawl.actions.defect.ChannelAction;
import com.megacrit.cardcrawl.actions.unique.AddCardToDeckAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.status.Dazed;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.orbs.AbstractOrb;
import toomanyorbs.actions.CallAction;
import toomanyorbs.actions.TriggerSpecificOrbPassiveAction;
import toomanyorbs.orbs.Circuit;
import toomanyorbs.orbs.Disease;
import toomanyorbs.orbs.Rot;
import toomanyorbs.orbs.Virus;
import toomanyorbs.powers.IterationPower;
import toomanyorbs.util.CardStats;

public class Hack extends BaseCard {

    public static final String ID = makeID("Hack");

    private static final CardStats info = new CardStats(
            CardColor.BLUE, //The card color. If you're making your own character, it'll look something like this. Otherwise, it'll be CardColor.RED or similar for a basegame character color.
            CardType.SKILL, //The type. ATTACK/SKILL/POWER/CURSE/STATUS
            CardRarity.COMMON, //Rarity. BASIC is for starting cards, then there's COMMON/UNCOMMON/RARE, and then SPECIAL and CURSE. SPECIAL is for cards you only get from events. Curse is for curses, except for special curses like Curse of the Bell and Necronomicurse.
            CardTarget.SELF, //The target. Single target is ENEMY, all enemies is ALL_ENEMY. Look at cards similar to what you want to see what to use.
            1 //The card's base cost. -1 is X cost, -2 is no cost for unplayable cards like curses, or Reflex.
    );

    //These will be used in the constructor. Technically you can just use the values directly,
    //but constants at the top of the file are easy to adjust.
    private static final int CHANNEL = 1;
    private static final int BLOCK = 7;
    private static final int UPG_BLOCK = 10;

    public Hack() {
        super(ID, info);
        setBlock(BLOCK,UPG_BLOCK);
        setMagic(CHANNEL);
    }

    @Override
    public void use(AbstractPlayer player, AbstractMonster monster) {

        addToBot(new GainBlockAction(player, this.block));

        if(!player.hasEmptyOrb())
        {
            AbstractOrb newOrb = new Virus();
            addToBot(new ChannelAction(newOrb));
        }
    }

    @Override
    public void triggerOnGlowCheck() {
        this.glowColor = !AbstractDungeon.player.hasEmptyOrb() ?
                AbstractCard.GOLD_BORDER_GLOW_COLOR : AbstractCard.BLUE_BORDER_GLOW_COLOR;
    }
}
