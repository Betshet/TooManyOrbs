package toomanyorbs.powers;

import com.megacrit.cardcrawl.actions.common.RemoveSpecificPowerAction;
import com.megacrit.cardcrawl.actions.defect.ChannelAction;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.orbs.AbstractOrb;
import toomanyorbs.orbs.Disease;
import toomanyorbs.orbs.Rot;
import toomanyorbs.orbs.Static;
import toomanyorbs.orbs.Toxic;

import static toomanyorbs.TooManyOrbs.makeID;

public class IterationPower extends BasePower {
    public static final String POWER_ID = makeID("IterationPower");
    private static final PowerType TYPE = PowerType.BUFF;
    private static final boolean TURN_BASED = false;

    //The only thing TURN_BASED controls is the color of the number on the power icon.
    //Turn based powers are white, non-turn based powers are red or green depending on if their amount is positive or negative.
    //For a power to actually decrease/go away on its own they do it themselves.
    //Look at powers that do this like VulnerablePower and DoubleTapPower.

    public IterationPower(AbstractCreature owner, int amount) {
        super(POWER_ID, TYPE, TURN_BASED, owner, amount);
    }

    public void atStartOfTurn() {
        for (int i = 0; i < this.amount; i++){
            switch (AbstractDungeon.cardRandomRng.random(0, 1))
            {
                case 0:
                    addToBot(new ChannelAction(new Static()));
                    break;
                case 1:
                    addToBot(new ChannelAction(new Toxic()));
                    break;
            }
        }
        addToBot(new RemoveSpecificPowerAction(this.owner, this.owner, POWER_ID));
    }

    public void updateDescription() {
        this.description = DESCRIPTIONS[0] + amount + DESCRIPTIONS[1] + amount + DESCRIPTIONS[2];
    }
}
