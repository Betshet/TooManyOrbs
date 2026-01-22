package toomanyorbs.actions;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.orbs.AbstractOrb;

public class LeechIncreaseAction extends AbstractGameAction {

    private AbstractOrb orb;
    private int amount;

    public LeechIncreaseAction(AbstractOrb orb, int amount){
        this.orb = orb;
        this.amount = amount;
    }

    public void update() {
        this.orb.evokeAmount += amount;
        this.orb.updateDescription();
        this.isDone = true;
    }
}
