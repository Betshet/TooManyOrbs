package toomanyorbs.actions;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.orbs.AbstractOrb;

import java.util.ArrayList;

public class TriggerSpecificOrbEvokeAction extends AbstractGameAction {

    private final AbstractOrb orb_target;

    public TriggerSpecificOrbEvokeAction(AbstractOrb orb_target){
        this.orb_target = orb_target;
        this.duration = Settings.ACTION_DUR_FAST;
        this.actionType = ActionType.DAMAGE;
    }

    @Override
    public void update() {
        ArrayList<AbstractGameAction> tempActionList = new ArrayList<>(AbstractDungeon.actionManager.actions);
        AbstractDungeon.actionManager.actions.clear();

        if (this.duration == Settings.ACTION_DUR_FAST && this.orb_target != null) {
            AbstractDungeon.player.orbs.remove(this.orb_target);
            AbstractDungeon.player.orbs.add(0, this.orb_target);
            AbstractDungeon.player.evokeOrb();
        }

        AbstractDungeon.actionManager.actions.addAll(tempActionList);

        this.tickDuration();

    }
}
