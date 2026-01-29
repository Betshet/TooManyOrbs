package toomanyorbs.cards;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import toomanyorbs.util.CardStats;

public class RandomAccessMemory_v2 extends BaseCard {

    public static final String ID = makeID("RandomAccessMemory_v2");

    private static final CardStats info = new CardStats(
            CardColor.COLORLESS, //The card color. If you're making your own character, it'll look something like this. Otherwise, it'll be CardColor.RED or similar for a basegame character color.
            CardType.SKILL, //The type. ATTACK/SKILL/POWER/CURSE/STATUS
            CardRarity.SPECIAL, //Rarity. BASIC is for starting cards, then there's COMMON/UNCOMMON/RARE, and then SPECIAL and CURSE. SPECIAL is for cards you only get from events. Curse is for curses, except for special curses like Curse of the Bell and Necronomicurse.
            CardTarget.SELF, //The target. Single target is ENEMY, all enemies is ALL_ENEMY. Look at cards similar to what you want to see what to use.
            0 //The card's base cost. -1 is X cost, -2 is no cost for unplayable cards like curses, or Reflex.
    );

    //These will be used in the constructor. Technically you can just use the values directly,
    //but constants at the top of the file are easy to adjust.
    private static final int BLOCK = 2;
    private static final int UPG_BLOCK = 2;

    public RandomAccessMemory_v2() {
        super(ID, info);
        this.setSelfRetain(true);
        this.setExhaust(true);
        setBlock(BLOCK,UPG_BLOCK);
    }

    public RandomAccessMemory_v2(int upgrades) {
        super(ID, info);
        this.setSelfRetain(true);
        this.setExhaust(true);

        this.upgraded = true;
        this.timesUpgraded = upgrades;
        setBlock(BLOCK + (UPG_BLOCK * upgrades),UPG_BLOCK);

        this.name = cardStrings.NAME + "+" + this.timesUpgraded;
        initializeTitle();
    }

    @Override
    public void use(AbstractPlayer player, AbstractMonster monster) {

        addToBot(new GainBlockAction(player,this.block) );
    }

    @Override
    public void upgrade() {
        upgradeBlock(UPG_BLOCK);
        this.timesUpgraded++;
        this.upgraded = true;
        this.name = cardStrings.NAME + "+" + this.timesUpgraded;
        initializeTitle();
    }

    @Override
    public boolean canUpgrade()
    {
        return true;
    }

    @Override
    public AbstractCard makeCopy() {
        return new RandomAccessMemory_v2(this.timesUpgraded);
    }
}
