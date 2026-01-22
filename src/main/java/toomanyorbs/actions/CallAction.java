package toomanyorbs.actions;

import com.badlogic.gdx.graphics.Color;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.orbs.AbstractOrb;
import com.megacrit.cardcrawl.vfx.combat.FlashAtkImgEffect;

public class CallAction extends AbstractGameAction {

    AbstractOrb orbToCall;

    public CallAction(AbstractOrb orbToCall) {
        this.orbToCall = orbToCall;
    }

    public void update() {
        if (orbToCall != null) {
            orbToCall.onStartOfTurn();
            orbToCall.onEndOfTurn();
        }
        this.isDone = true;
    }
}
