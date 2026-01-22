package toomanyorbs.cards;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.orbs.AbstractOrb;
import com.megacrit.cardcrawl.powers.LockOnPower;
import toomanyorbs.util.CardStats;

public class FullArsenal extends BaseCard {

    public static final String ID = makeID("FullArsenal");

    private static final CardStats info = new CardStats(
            CardColor.BLUE, //The card color. If you're making your own character, it'll look something like this. Otherwise, it'll be CardColor.RED or similar for a basegame character color.
            CardType.ATTACK, //The type. ATTACK/SKILL/POWER/CURSE/STATUS
            CardRarity.UNCOMMON, //Rarity. BASIC is for starting cards, then there's COMMON/UNCOMMON/RARE, and then SPECIAL and CURSE. SPECIAL is for cards you only get from events. Curse is for curses, except for special curses like Curse of the Bell and Necronomicurse.
            CardTarget.ENEMY, //The target. Single target is ENEMY, all enemies is ALL_ENEMY. Look at cards similar to what you want to see what to use.
            1 //The card's base cost. -1 is X cost, -2 is no cost for unplayable cards like curses, or Reflex.
    );

    private static final int DAMAGE = 12;
    private static final int UPG_DAMAGE = 4;
    private static final int LOCKON = 1;



    public FullArsenal() {
        super(ID, info);
        setDamage(DAMAGE,UPG_DAMAGE);
        setMagic(LOCKON);
    }

    @Override
    public boolean canUse(AbstractPlayer p, AbstractMonster m) {
        boolean canUse = super.canUse(p, m);
        if(!canUse) return false;

        if(p.filledOrbCount() < 4) return false;
        for(AbstractOrb orb : p.orbs)
        {
            if(orb instanceof com.megacrit.cardcrawl.orbs.EmptyOrbSlot) continue;
            for(AbstractOrb compareOrb : p.orbs)
            {
                if(compareOrb instanceof com.megacrit.cardcrawl.orbs.EmptyOrbSlot) continue;
                if(compareOrb.ID.equals(orb.ID) && compareOrb != orb)
                {
                    return false;
                }
            }
        }
        return true;

    }

    @Override
    public void use(AbstractPlayer player, AbstractMonster monster) {

        addToBot((new DamageAction(monster,new DamageInfo(player, this.damage, DamageInfo.DamageType.NORMAL))));
        addToBot(new ApplyPowerAction(monster, player, new LockOnPower(monster, this.magicNumber)));
    }
}
