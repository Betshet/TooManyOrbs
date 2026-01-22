package toomanyorbs.orbs;

import com.megacrit.cardcrawl.actions.animations.VFXAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.MakeTempCardInHandAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.OrbStrings;
import com.megacrit.cardcrawl.powers.BufferPower;
import com.megacrit.cardcrawl.powers.ThornsPower;
import com.megacrit.cardcrawl.vfx.combat.OrbFlareEffect;
import toomanyorbs.cards.RandomAccessMemory_v1;
import toomanyorbs.cards.RandomAccessMemory_v2;
import toomanyorbs.cards.RandomAccessMemory_v3;

import static com.megacrit.cardcrawl.dungeons.AbstractDungeon.actionManager;
import static toomanyorbs.TooManyOrbs.*;

public class RAM extends BaseOrb {

    public static final String ORB_ID = makeID("RAM");
    private static final OrbStrings orbString = CardCrawlGame.languagePack.getOrbString(ORB_ID);
    public static final String[] DESC = orbString.DESCRIPTION;

    public RAM()
    {
        this.ID = ORB_ID;
        this.img = ORB_RAM;
        this.name = orbString.NAME;
        this.baseEvokeAmount = 1;
        this.evokeAmount = this.baseEvokeAmount;
        this.basePassiveAmount = 1;
        this.passiveAmount = this.basePassiveAmount;
        updateDescription();
        this.channelAnimTimer = 0.5F;
    }

    public void onStartOfTurn() {

        float speedTime = 0.6F / (float) AbstractDungeon.player.orbs.size();
        if (Settings.FAST_MODE)
            speedTime = 0.0F;
        AbstractDungeon.actionManager.addToBottom(new VFXAction(new OrbFlareEffect(this, OrbFlareEffect.OrbFlareColor.PLASMA), speedTime));

        for(int i = 0; i < this.passiveAmount; i++) {
            switch (AbstractDungeon.cardRandomRng.random(0, 2)) {
                case 0:
                    actionManager.addToBottom(new MakeTempCardInHandAction(new RandomAccessMemory_v1(), 1));
                    break;
                case 1:
                    actionManager.addToBottom(new MakeTempCardInHandAction(new RandomAccessMemory_v2(), 1));
                    break;
                case 2:
                    actionManager.addToBottom(new MakeTempCardInHandAction(new RandomAccessMemory_v3(), 1));
                    break;
            }
        }

        updateDescription();
    }

    @Override
    public void updateDescription() {
        applyFocus();
        this.description = DESC[0] + this.passiveAmount + DESC[1];
    }

    @Override
    public void onEvoke() {

        for(AbstractCard card : AbstractDungeon.player.hand.group)
        {
            if(card instanceof RandomAccessMemory_v1 || card instanceof RandomAccessMemory_v2 || card instanceof RandomAccessMemory_v3)
            {
                card.upgrade();
            }
        }
    }

}
