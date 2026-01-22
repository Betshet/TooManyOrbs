package toomanyorbs.cards;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.ReducePowerAction;
import com.megacrit.cardcrawl.actions.defect.ChannelAction;
import com.megacrit.cardcrawl.actions.utility.WaitAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.orbs.AbstractOrb;
import com.megacrit.cardcrawl.powers.AbstractPower;
import com.megacrit.cardcrawl.powers.FocusPower;
import toomanyorbs.actions.TriggerSpecificOrbEvokeAction;
import toomanyorbs.actions.TriggerSpecificOrbPassiveAction;
import toomanyorbs.powers.PathfindingPower;
import toomanyorbs.powers.TrojanPower;
import toomanyorbs.util.CardStats;

public class Trojan extends BaseCard {

    public static final String ID = makeID("Trojan");

    private static final CardStats info = new CardStats(
            CardColor.BLUE, //The card color. If you're making your own character, it'll look something like this. Otherwise, it'll be CardColor.RED or similar for a basegame character color.
            CardType.POWER, //The type. ATTACK/SKILL/POWER/CURSE/STATUS
            CardRarity.RARE, //Rarity. BASIC is for starting cards, then there's COMMON/UNCOMMON/RARE, and then SPECIAL and CURSE. SPECIAL is for cards you only get from events. Curse is for curses, except for special curses like Curse of the Bell and Necronomicurse.
            CardTarget.SELF, //The target. Single target is ENEMY, all enemies is ALL_ENEMY. Look at cards similar to what you want to see what to use.
            3 //The card's base cost. -1 is X cost, -2 is no cost for unplayable cards like curses, or Reflex.
    );

    private static final int CHANNEL = 1;



    public Trojan() {
        super(ID, info);
        setCostUpgrade(2);
        setRandomOrbCard(true);
        setMagic(CHANNEL);
    }

    @Override
    public void use(AbstractPlayer player, AbstractMonster monster) {
        addToBot( new ApplyPowerAction(player, player, new TrojanPower(player, this.magicNumber)));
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
