package toomanyorbs.orbs;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.animations.VFXAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.OrbStrings;
import com.megacrit.cardcrawl.orbs.AbstractOrb;
import com.megacrit.cardcrawl.powers.*;
import com.megacrit.cardcrawl.vfx.combat.OrbFlareEffect;
import toomanyorbs.powers.CircuitPower;

import java.util.ArrayList;

import static com.megacrit.cardcrawl.dungeons.AbstractDungeon.actionManager;
import static toomanyorbs.TooManyOrbs.*;

public class Circuit extends BaseOrb {

    public static final String ORB_ID = makeID("Circuit");
    private static final OrbStrings orbString = CardCrawlGame.languagePack.getOrbString(ORB_ID);
    public static final String[] DESC = orbString.DESCRIPTION;

    public Circuit()
    {
        this.ID = ORB_ID;
        this.img = ORB_CIRCUIT;
        this.name = orbString.NAME;
        this.baseEvokeAmount = 1;
        this.evokeAmount = this.baseEvokeAmount;
        this.basePassiveAmount = 1;
        this.passiveAmount = this.basePassiveAmount;
        updateDescription();
        this.channelAnimTimer = 0.5F;
    }

    public void onStartOfTurn() {


        actionManager.addToBottom(
                new ApplyPowerAction(
                        AbstractDungeon.player,
                        AbstractDungeon.player,
                        new FocusPower(
                                AbstractDungeon.player,
                                this.passiveAmount
                        )
                )
        );

        actionManager.addToBottom(
                new ApplyPowerAction(
                        AbstractDungeon.player,
                        AbstractDungeon.player,
                        new CircuitPower(
                                AbstractDungeon.player,
                                this.passiveAmount
                        )
                )
        );

        float speedTime = 0.6F / (float) AbstractDungeon.player.orbs.size();
        if (Settings.FAST_MODE)
            speedTime = 0.0F;

        AbstractDungeon.actionManager.addToTop(new VFXAction(new OrbFlareEffect(this, OrbFlareEffect.OrbFlareColor.LIGHTNING), speedTime));

        updateDescription();
    }


    @Override
    public void updateDescription() {
        this.description = DESC[0] + this.passiveAmount + DESC[1];
    }

    @Override
    public void onEvoke() {

        ArrayList<AbstractGameAction> tempActionList = new ArrayList<>(AbstractDungeon.actionManager.actions);
        AbstractDungeon.actionManager.actions.clear();

        for(AbstractOrb orb : AbstractDungeon.player.orbs) {
            if(!this.getClass().isInstance(orb))
            {
                orb.onStartOfTurn();
                orb.onEndOfTurn();
            }
        }
        AbstractDungeon.actionManager.actions.addAll(tempActionList);
    }

    @Override
    public void applyFocus() {

    }
}
