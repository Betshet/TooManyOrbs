package toomanyorbs.cards;

import com.badlogic.gdx.Game;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.GameActionManager;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.defect.ChannelAction;
import com.megacrit.cardcrawl.actions.defect.IncreaseMaxOrbAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import toomanyorbs.orbs.Disease;
import toomanyorbs.orbs.Leech;
import toomanyorbs.orbs.RAM;
import toomanyorbs.orbs.Rot;
import toomanyorbs.util.CardStats;

import static toomanyorbs.TooManyOrbs.modID;

public class Append extends BaseCard {

    public static final String ID = makeID("Append");

    private static final CardStats info = new CardStats(
            CardColor.BLUE, //The card color. If you're making your own character, it'll look something like this. Otherwise, it'll be CardColor.RED or similar for a basegame character color.
            CardType.SKILL, //The type. ATTACK/SKILL/POWER/CURSE/STATUS
            CardRarity.UNCOMMON, //Rarity. BASIC is for starting cards, then there's COMMON/UNCOMMON/RARE, and then SPECIAL and CURSE. SPECIAL is for cards you only get from events. Curse is for curses, except for special curses like Curse of the Bell and Necronomicurse.
            CardTarget.SELF, //The target. Single target is ENEMY, all enemies is ALL_ENEMY. Look at cards similar to what you want to see what to use.
            1 //The card's base cost. -1 is X cost, -2 is no cost for unplayable cards like curses, or Reflex.
    );

    private static final int CHANNEL = 1;
    private static final int THRESHOLD = 3;
    private static final int UPG_THRESHOLD = -1;


    public Append() {
        super(ID, info);

        setCustomVar("C", CHANNEL);
        setMagic(THRESHOLD,UPG_THRESHOLD);
    }

    @Override
    public void use(AbstractPlayer player, AbstractMonster monster) {

        addToBot((new IncreaseMaxOrbAction(1)));

        if(AbstractDungeon.actionManager.orbsChanneledThisTurn.size() >= this.magicNumber) {
            addToBot(new ChannelAction(new RAM()));
        }
    }

    @Override
    public void triggerOnGlowCheck() {
        this.glowColor = (AbstractDungeon.actionManager.orbsChanneledThisTurn.size() >= this.magicNumber) ?
                AbstractCard.GOLD_BORDER_GLOW_COLOR : AbstractCard.BLUE_BORDER_GLOW_COLOR;    }
}
