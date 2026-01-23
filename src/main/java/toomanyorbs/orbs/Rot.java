package toomanyorbs.orbs;

import com.badlogic.gdx.graphics.Texture;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.animations.VFXAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.OrbStrings;
import com.megacrit.cardcrawl.powers.*;
import com.megacrit.cardcrawl.vfx.combat.OrbFlareEffect;

import static com.megacrit.cardcrawl.helpers.ImageMaster.loadImage;
import static toomanyorbs.TooManyOrbs.ORB_ROT;
import static toomanyorbs.TooManyOrbs.makeID;

public class Rot extends BaseOrb {

    public static final String ORB_ID = makeID("Rot");
    private static final OrbStrings orbString = CardCrawlGame.languagePack.getOrbString(ORB_ID);
    public static final String[] DESC = orbString.DESCRIPTION;

    public Rot()
    {
        this.ID = ORB_ID;
        this.img = ORB_ROT;
        this.name = orbString.NAME;
        this.baseEvokeAmount = 1;
        this.evokeAmount = this.baseEvokeAmount;
        this.basePassiveAmount = 1;
        this.passiveAmount = this.basePassiveAmount;
        updateDescription();
        this.channelAnimTimer = 0.5F;
    }

    public void onStartOfTurn() {

        AbstractCreature abstractMonster = AbstractDungeon.getRandomMonster();
        AbstractCreature abstractPlayer = AbstractDungeon.player;
        if (abstractMonster != null)
        {

            float speedTime = 0.6F / (float) AbstractDungeon.player.orbs.size();
            if (Settings.FAST_MODE)
                speedTime = 0.0F;

            AbstractDungeon.actionManager.addToBottom(new VFXAction(new OrbFlareEffect(this, OrbFlareEffect.OrbFlareColor.DARK), speedTime));
            AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction((AbstractCreature)abstractMonster, abstractPlayer, new WeakPower((AbstractCreature)abstractMonster, this.passiveAmount, false), this.passiveAmount, true, AbstractGameAction.AttackEffect.NONE));
        }

        updateDescription();
    }

    @Override
    public void updateDescription() {
        applyFocus();
        this.description = DESC[0] + this.passiveAmount + DESC[1] + this.evokeAmount + DESC[2] + this.evokeAmount + DESC[3];
    }

    @Override
    public void onEvoke() {
        AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(AbstractDungeon.player, AbstractDungeon.player, new DexterityPower(AbstractDungeon.player, evokeAmount), evokeAmount));
        AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(AbstractDungeon.player, AbstractDungeon.player, new LoseDexterityPower(AbstractDungeon.player, evokeAmount), evokeAmount));
    }

}
