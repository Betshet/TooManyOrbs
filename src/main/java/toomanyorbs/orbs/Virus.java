package toomanyorbs.orbs;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.animations.VFXAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.OrbStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.orbs.AbstractOrb;
import com.megacrit.cardcrawl.powers.FocusPower;
import com.megacrit.cardcrawl.powers.LockOnPower;
import com.megacrit.cardcrawl.vfx.combat.OrbFlareEffect;
import toomanyorbs.powers.CircuitPower;

import java.util.ArrayList;

import static com.megacrit.cardcrawl.dungeons.AbstractDungeon.actionManager;
import static com.megacrit.cardcrawl.dungeons.AbstractDungeon.getRandomMonster;
import static toomanyorbs.TooManyOrbs.*;

public class Virus extends BaseOrb {

    public static final String ORB_ID = makeID("Virus");
    private static final OrbStrings orbString = CardCrawlGame.languagePack.getOrbString(ORB_ID);
    public static final String[] DESC = orbString.DESCRIPTION;

    public Virus()
    {
        this.ID = ORB_ID;
        this.img = ORB_VIRUS;
        this.name = orbString.NAME;
        this.baseEvokeAmount = 1;
        this.evokeAmount = this.baseEvokeAmount;
        this.basePassiveAmount = 1;
        this.passiveAmount = this.basePassiveAmount;
        updateDescription();
        this.channelAnimTimer = 0.5F;
    }

    public void onStartOfTurn() {

        AbstractMonster randomMonster = AbstractDungeon.getRandomMonster();
        AbstractDungeon.actionManager.addToTop(
                new ApplyPowerAction(
                        randomMonster,
                        AbstractDungeon.player,
                        new LockOnPower(randomMonster, this.passiveAmount)
                )
        );


        float speedTime = 0.6F / (float) AbstractDungeon.player.orbs.size();
        if (Settings.FAST_MODE)
            speedTime = 0.0F;

        AbstractDungeon.actionManager.addToTop(new VFXAction(new OrbFlareEffect(this, OrbFlareEffect.OrbFlareColor.PLASMA), speedTime));

        updateDescription();
    }

    @Override
    public void updateDescription() {
        this.description = DESC[0] + this.passiveAmount + DESC[1];
    }

    @Override
    public void applyFocus() {
        super.applyFocus();
        updateDescription();
    }

    @Override
    public void onEvoke() {
        AbstractDungeon.actionManager.addToTop(
            new DrawCardAction(AbstractDungeon.player, 1, false)
        );
    }

}
