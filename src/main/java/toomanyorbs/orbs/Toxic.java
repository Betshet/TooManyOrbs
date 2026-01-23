package toomanyorbs.orbs;

import com.megacrit.cardcrawl.actions.animations.VFXAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.actions.unique.DoublePoisonAction;
import com.megacrit.cardcrawl.actions.unique.TriplePoisonAction;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.OrbStrings;
import com.megacrit.cardcrawl.powers.LockOnPower;
import com.megacrit.cardcrawl.powers.PoisonPower;
import com.megacrit.cardcrawl.vfx.combat.OrbFlareEffect;

import static toomanyorbs.TooManyOrbs.*;

public class Toxic extends BaseOrb {

    public static final String ORB_ID = makeID("Toxic");
    private static final OrbStrings orbString = CardCrawlGame.languagePack.getOrbString(ORB_ID);
    public static final String[] DESC = orbString.DESCRIPTION;

    public Toxic()
    {
        this.ID = ORB_ID;
        this.img = ORB_TOXIC;
        this.name = orbString.NAME;
        this.baseEvokeAmount = 1;
        this.evokeAmount = this.baseEvokeAmount;
        this.basePassiveAmount = 2;
        this.passiveAmount = this.basePassiveAmount;
        updateDescription();
        this.channelAnimTimer = 0.5F;
    }

    public void onEndOfTurn() {

        AbstractCreature randomEnemy = AbstractDungeon.getMonsters().getRandomMonster(true);

        AbstractDungeon.actionManager.addToTop(
                new ApplyPowerAction(
                        randomEnemy,
                        AbstractDungeon.player,
                        new PoisonPower(randomEnemy, AbstractDungeon.player, passiveAmount)
                )
        );
        updateDescription();

        float speedTime = 0.6F / (float) AbstractDungeon.player.orbs.size();
        if (Settings.FAST_MODE)
            speedTime = 0.0F;

        AbstractDungeon.actionManager.addToTop(new VFXAction(new OrbFlareEffect(this, OrbFlareEffect.OrbFlareColor.LIGHTNING), speedTime));
    }

    @Override
    public void updateDescription() {
        applyFocus();
        this.description = DESC[0] + this.passiveAmount + DESC[1];
    }

    @Override
    public void onEvoke() {

        AbstractCreature smallestPoisonMonster = null;

        for (AbstractCreature monster : AbstractDungeon.getMonsters().monsters)
        {
            if (monster.hasPower(PoisonPower.POWER_ID) ) {
                smallestPoisonMonster = monster;
                break;
            }
        }

        if (smallestPoisonMonster == null) return;

        for (AbstractCreature monster : AbstractDungeon.getMonsters().monsters)
        {
            if (monster.hasPower(PoisonPower.POWER_ID)
                    && monster.getPower(PoisonPower.POWER_ID).amount < smallestPoisonMonster.getPower(PoisonPower.POWER_ID).amount) {
                smallestPoisonMonster = monster;
            }
        }

        if(smallestPoisonMonster.hasPower(LockOnPower.POWER_ID)
                && smallestPoisonMonster.getPower(LockOnPower.POWER_ID).amount > 0)
        {
            AbstractDungeon.actionManager.addToTop(
                new TriplePoisonAction(smallestPoisonMonster, AbstractDungeon.player)
            );
        }
        else
        {
            AbstractDungeon.actionManager.addToTop(
                    new DoublePoisonAction(smallestPoisonMonster, AbstractDungeon.player)
            );
        }
    }

}
