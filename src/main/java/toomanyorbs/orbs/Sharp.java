package toomanyorbs.orbs;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.animations.VFXAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.MakeTempCardInHandAction;
import com.megacrit.cardcrawl.actions.defect.GashAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.blue.Claw;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.OrbStrings;
import com.megacrit.cardcrawl.orbs.AbstractOrb;
import com.megacrit.cardcrawl.powers.FocusPower;
import com.megacrit.cardcrawl.vfx.combat.OrbFlareEffect;
import toomanyorbs.TooManyOrbs;
import toomanyorbs.powers.CircuitPower;

import java.util.ArrayList;

import static com.megacrit.cardcrawl.dungeons.AbstractDungeon.actionManager;
import static toomanyorbs.TooManyOrbs.*;

public class Sharp extends BaseOrb {

    public static final String ORB_ID = makeID("Sharp");
    private static final OrbStrings orbString = CardCrawlGame.languagePack.getOrbString(ORB_ID);
    public static final String[] DESC = orbString.DESCRIPTION;

    public Sharp()
    {
        this.ID = ORB_ID;
        this.img = ORB_SHARP;
        this.name = orbString.NAME;
        this.baseEvokeAmount = 1;
        this.evokeAmount = this.baseEvokeAmount;
        this.basePassiveAmount = 2;
        this.passiveAmount = this.basePassiveAmount;
        updateDescription();
        this.channelAnimTimer = 0.5F;
    }

    public void onEndOfTurn()
    {
        float speedTime = 0.2F / (float)AbstractDungeon.player.orbs.size();
        if (Settings.FAST_MODE)
            speedTime = 0.0F;
        AbstractDungeon.actionManager.addToBottom(new VFXAction(new OrbFlareEffect(this, OrbFlareEffect.OrbFlareColor.LIGHTNING), speedTime));


        for(AbstractCard c : AbstractDungeon.player.discardPile.group) {
            if (c instanceof Claw) {
                c.baseDamage += this.passiveAmount;
                c.applyPowers();
            }
        }

        for(AbstractCard c : AbstractDungeon.player.drawPile.group) {
            if (c instanceof Claw) {
                c.baseDamage += this.passiveAmount  ;
                c.applyPowers();
            }
        }

        for(AbstractCard c : AbstractDungeon.player.hand.group) {
            if (c instanceof Claw) {
                c.baseDamage += this.passiveAmount;
                c.applyPowers();
            }
        }

        clawTotalBuff += this.passiveAmount;
    }

    @Override
    public void updateDescription() {
        this.description = DESC[0] + this.passiveAmount + DESC[1];
    }

    @Override
    public void onEvoke() {
        AbstractCard newClaw = new Claw();
        newClaw.baseDamage = newClaw.baseDamage + clawTotalBuff;
        AbstractDungeon.actionManager.addToTop(
                new MakeTempCardInHandAction(
                        newClaw, 1
                )
        );
    }
}
