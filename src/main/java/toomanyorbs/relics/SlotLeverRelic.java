package toomanyorbs.relics;

import com.megacrit.cardcrawl.actions.defect.ChannelAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.orbs.AbstractOrb;
import toomanyorbs.cards.BaseCard;

import java.util.ArrayList;

import static toomanyorbs.TooManyOrbs.makeID;

public class SlotLeverRelic extends BaseRelic{

    private static final String RELIC_ID = makeID("SlotLeverRelic");
    private static final String IMAGE_NAME = "slot_lever";
    private static final AbstractCard.CardColor CARD_COLOR = AbstractCard.CardColor.BLUE;
    private static final RelicTier RELIC_TIER = RelicTier.RARE;
    private static final LandingSound RELIC_SFX = LandingSound.SOLID;

    public static final int ENERGY_GAIN = 1;

    public boolean gainedEnergyThisTurn = false;

    public SlotLeverRelic() {

        super(RELIC_ID, IMAGE_NAME, CARD_COLOR, RELIC_TIER, RELIC_SFX);
    }

    public static String getRelicID()
    {
        return RELIC_ID;
    }

    @Override
    public String getUpdatedDescription() {
        return DESCRIPTIONS[0];
    }

    public void GainEnergy()
    {
        if(!this.gainedEnergyThisTurn)
        {
            this.gainedEnergyThisTurn = true;
            this.flash();
            AbstractDungeon.player.gainEnergy(SlotLeverRelic.ENERGY_GAIN);
        }
    }

    @Override
    public void atTurnStart() {
        super.atTurnStart();
        this.gainedEnergyThisTurn = false;
    }
}
