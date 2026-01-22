package toomanyorbs.actions;

import com.badlogic.gdx.graphics.Color;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.orbs.AbstractOrb;
import com.megacrit.cardcrawl.vfx.combat.FlashAtkImgEffect;

public class LeechPassiveAction extends AbstractGameAction {

    private DamageInfo info;
    private AbstractOrb orb;

    public LeechPassiveAction(AbstractCreature target, DamageInfo info, AbstractOrb orb){
        this.info = info;
        this.orb = orb;
        this.target = target;
        setValues(target, info);
        this.damageType = DamageInfo.DamageType.THORNS;
        this.actionType = AbstractGameAction.ActionType.DAMAGE;
        this.attackEffect = AbstractGameAction.AttackEffect.POISON;
    }

    public void update() {

        if (shouldCancelAction()) {
            this.isDone = true;
            return;
        }

        tickDuration();

        if(this.isDone) {
            this.target.tint.color.set(Color.CHARTREUSE.cpy());
            this.target.tint.changeColor(Color.WHITE.cpy());
            AbstractDungeon.effectList.add(new FlashAtkImgEffect(this.target.hb.cX, this.target.hb.cY, this.attackEffect));

            this.info.output = AbstractOrb.applyLockOn(this.target, this.info.base);
            this.target.damage(this.info);

            if(this.target.lastDamageTaken > 0) {
                AbstractDungeon.actionManager.addToTop(
                        new LeechIncreaseAction(this.orb, this.target.lastDamageTaken)
                );
            }
        }
    }
}
