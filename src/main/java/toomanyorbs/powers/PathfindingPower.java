package toomanyorbs.powers;

import com.megacrit.cardcrawl.actions.defect.ChannelAction;
import com.megacrit.cardcrawl.actions.defect.IncreaseMaxOrbAction;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.orbs.AbstractOrb;

import java.util.ArrayList;

import static toomanyorbs.TooManyOrbs.makeID;

public class PathfindingPower extends BasePower {
    public static final String POWER_ID = makeID("PathfindingPower");
    private static final PowerType TYPE = PowerType.BUFF;
    private static final boolean TURN_BASED = false;

    private int tempOrbChanneled = 0;

    //The only thing TURN_BASED controls is the color of the number on the power icon.
    //Turn based powers are white, non-turn based powers are red or green depending on if their amount is positive or negative.
    //For a power to actually decrease/go away on its own they do it themselves.
    //Look at powers that do this like VulnerablePower and DoubleTapPower.

    public PathfindingPower(AbstractCreature owner, int amount) {
        super(POWER_ID, TYPE, TURN_BASED, owner, amount);

        tempOrbChanneled = AbstractDungeon.actionManager.orbsChanneledThisCombat.size();
    }

    @Override
    public void update(int slot) {
        super.update(slot);
        ArrayList<AbstractOrb> orbsCombat = AbstractDungeon.actionManager.orbsChanneledThisCombat;
        int newOrbs = orbsCombat.size() - tempOrbChanneled;
        if (newOrbs > 0)
        {
            for(int i = orbsCombat.size() -1; i >= tempOrbChanneled; i--)
            {
                AbstractOrb orbToCheck = orbsCombat.get(i);
                boolean multipleFound = false;
                for(AbstractOrb orb : orbsCombat){

                    if (orb.ID.equals(orbToCheck.ID) && !orb.equals(orbToCheck)) {
                        multipleFound = true;
                        break;
                    }
                }
                if(!multipleFound) AbstractDungeon.actionManager.addToTop(new IncreaseMaxOrbAction(this.amount));
            }

            tempOrbChanneled = orbsCombat.size();
        }
    }

    public void updateDescription() {
        this.description = DESCRIPTIONS[0] + amount + DESCRIPTIONS[1];
    }
}
