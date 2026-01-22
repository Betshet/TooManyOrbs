package toomanyorbs.orbs;

import com.megacrit.cardcrawl.actions.common.HealAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.OrbStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.AbstractPower;
import com.megacrit.cardcrawl.powers.FocusPower;
import toomanyorbs.actions.LeechPassiveAction;

import static toomanyorbs.TooManyOrbs.*;

public class Leech extends BaseOrb {

    public static final String ORB_ID = makeID("Leech");
    private static final OrbStrings orbString = CardCrawlGame.languagePack.getOrbString(ORB_ID);
    public static final String[] DESC = orbString.DESCRIPTION;


    public Leech()
    {
        this.ID = ORB_ID;
        this.img = ORB_LEECH;
        this.name = orbString.NAME;
        this.baseEvokeAmount = 0;
        this.evokeAmount = this.baseEvokeAmount;
        this.basePassiveAmount = 1;
        this.passiveAmount = this.basePassiveAmount;
        updateDescription();
        this.channelAnimTimer = 0.5F;
    }

    public void onEndOfTurn() {

        AbstractMonster randomMonster = AbstractDungeon.getMonsters().getRandomMonster();

        if(randomMonster != null) {
            AbstractDungeon.actionManager.addToBottom(
                    new LeechPassiveAction(
                            randomMonster,
                            new DamageInfo(AbstractDungeon.player, this.passiveAmount, DamageInfo.DamageType.THORNS),
                            this
                    )
            );
        }

        updateDescription();
    }

    @Override
    public void updateDescription() {
        applyFocus();
        this.description = DESC[0] + this.passiveAmount + DESC[1] + this.evokeAmount;
    }

    @Override
    public void applyFocus(){
        AbstractPower power = AbstractDungeon.player.getPower(FocusPower.POWER_ID);
        if (power != null) {
            this.passiveAmount = Math.max(0, this.basePassiveAmount + power.amount);
        } else {
            this.passiveAmount = this.basePassiveAmount;
        }
    }

    @Override
    public void onEvoke() {
        AbstractDungeon.actionManager.addToTop(new HealAction(AbstractDungeon.player, AbstractDungeon.player, this.evokeAmount));
    }

}
