package toomanyorbs.actions;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.orbs.AbstractOrb;

import java.util.ArrayList;

public class TriggerSpecificOrbPassiveAction extends AbstractGameAction {

    private final AbstractOrb orb_target;

    public TriggerSpecificOrbPassiveAction(AbstractOrb orb_target){
        this.orb_target = orb_target;
    }

    @Override
    public void update() {
        ArrayList<AbstractGameAction> tempActionList = new ArrayList<>(AbstractDungeon.actionManager.actions);
        AbstractDungeon.actionManager.actions.clear();

        orb_target.onStartOfTurn();
        orb_target.onEndOfTurn();

        AbstractDungeon.actionManager.actions.addAll(tempActionList);

        this.isDone = true;
    }
}
