package toomanyorbs.relics;

import basemod.devcommands.relic.Relic;
import com.megacrit.cardcrawl.actions.defect.ChannelAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.orbs.AbstractOrb;

import static toomanyorbs.TooManyOrbs.makeID;

public class GlitchedChipRelic extends BaseRelic{

    private static final String RELIC_ID = makeID("GlitchedChipRelic");
    private static final String IMAGE_NAME = "glitched_chip";
    private static final AbstractCard.CardColor CARD_COLOR = AbstractCard.CardColor.BLUE;
    private static final RelicTier RELIC_TIER = RelicTier.COMMON;
    private static final LandingSound RELIC_SFX = LandingSound.FLAT;

    public GlitchedChipRelic() {
        super(RELIC_ID, IMAGE_NAME, CARD_COLOR, RELIC_TIER, RELIC_SFX);
    }

    @Override
    public void atTurnStartPostDraw() {
        super.atTurnStartPostDraw();
        this.counter++;
        if(this.counter == 2)
        {
            flash();
            AbstractDungeon.actionManager.addToBottom( new ChannelAction(AbstractOrb.getRandomOrb(true)));
            this.counter = 0;
        }
    }

    @Override
    public void onEquip() {
        super.onEquip();

        this.counter = 1;
    }

    @Override
    public String getUpdatedDescription() {
        return DESCRIPTIONS[0];
    }
}
