package toomanyorbs.powers;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAllEnemiesAction;
import com.megacrit.cardcrawl.actions.defect.IncreaseMaxOrbAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.orbs.AbstractOrb;

import java.util.ArrayList;

import static toomanyorbs.TooManyOrbs.makeID;

public class LauncherPower extends BasePower {
    public static final String POWER_ID = makeID("LauncherPower");
    private static final PowerType TYPE = PowerType.BUFF;
    private static final boolean TURN_BASED = false;

    private int tempOrbChanneled = 0;

    //The only thing TURN_BASED controls is the color of the number on the power icon.
    //Turn based powers are white, non-turn based powers are red or green depending on if their amount is positive or negative.
    //For a power to actually decrease/go away on its own they do it themselves.
    //Look at powers that do this like VulnerablePower and DoubleTapPower.

    public LauncherPower(AbstractCreature owner, int amount) {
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
            AbstractDungeon.actionManager.addToTop(new DamageAllEnemiesAction(
                    AbstractDungeon.player,
                    this.amount,
                    DamageInfo.DamageType.THORNS,
                    AbstractGameAction.AttackEffect.SLASH_HORIZONTAL)
            );

            tempOrbChanneled = orbsCombat.size();
        }
    }

    public void updateDescription() {
        this.description = DESCRIPTIONS[0] + amount + DESCRIPTIONS[1];
    }
}
