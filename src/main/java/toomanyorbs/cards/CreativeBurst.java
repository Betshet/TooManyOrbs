package toomanyorbs.cards;

import com.evacipated.cardcrawl.mod.stslib.actions.defect.EvokeSpecificOrbAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.MakeTempCardInDiscardAction;
import com.megacrit.cardcrawl.actions.common.ReducePowerAction;
import com.megacrit.cardcrawl.actions.defect.ChannelAction;
import com.megacrit.cardcrawl.actions.unique.AddCardToDeckAction;
import com.megacrit.cardcrawl.actions.utility.WaitAction;
import com.megacrit.cardcrawl.cards.tempCards.Shiv;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.orbs.AbstractOrb;
import com.megacrit.cardcrawl.powers.FocusPower;
import toomanyorbs.actions.TriggerSpecificOrbEvokeAction;
import toomanyorbs.actions.TriggerSpecificOrbPassiveAction;
import toomanyorbs.util.CardStats;

public class CreativeBurst extends BaseCard {

    public static final String ID = makeID("CreativeBurst");

    private static final CardStats info = new CardStats(
            CardColor.BLUE, //The card color. If you're making your own character, it'll look something like this. Otherwise, it'll be CardColor.RED or similar for a basegame character color.
            CardType.SKILL, //The type. ATTACK/SKILL/POWER/CURSE/STATUS
            CardRarity.UNCOMMON, //Rarity. BASIC is for starting cards, then there's COMMON/UNCOMMON/RARE, and then SPECIAL and CURSE. SPECIAL is for cards you only get from events. Curse is for curses, except for special curses like Curse of the Bell and Necronomicurse.
            CardTarget.SELF, //The target. Single target is ENEMY, all enemies is ALL_ENEMY. Look at cards similar to what you want to see what to use.
            2 //The card's base cost. -1 is X cost, -2 is no cost for unplayable cards like curses, or Reflex.
    );

    private static final int FOCUSGAIN = 5;
    private static final int UPG_FOCUSGAIN = 2;
    private static final int STATUS_CARDS = 3;



    public CreativeBurst() {
        super(ID, info);

        setMagic(FOCUSGAIN,UPG_FOCUSGAIN);

        setCustomVar("S", STATUS_CARDS);
        setRandomOrbCard(true);
        this.cardsToPreview = new Blank();
    }

    @Override
    public void use(AbstractPlayer player, AbstractMonster monster) {
        AbstractOrb orbToChannel = AbstractOrb.getRandomOrb(true);

        addToBot( new ApplyPowerAction(player, player, new FocusPower(player, this.magicNumber)));
        addToBot( new WaitAction(.1F));

        addToBot( new ChannelAction(orbToChannel));
        addToBot( new WaitAction(.1F));

        addToBot( new TriggerSpecificOrbPassiveAction(orbToChannel));
        addToBot( new WaitAction(.1F));

        addToBot( new TriggerSpecificOrbEvokeAction(orbToChannel));
        addToBot( new WaitAction(.1F));

        addToBot( new ReducePowerAction(player, player, "Focus", this.magicNumber));
        addToBot( new WaitAction(.1F));

        addToBot( new MakeTempCardInDiscardAction(new Blank(), STATUS_CARDS));
    }
}
