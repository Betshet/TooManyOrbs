package toomanyorbs.actions;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.defect.ChannelAction;
import com.megacrit.cardcrawl.actions.utility.WaitAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.orbs.AbstractOrb;
import com.megacrit.cardcrawl.ui.panels.EnergyPanel;

public class JackpotAction extends AbstractGameAction {

    private boolean freeToPlayOnce = false;
    private final AbstractPlayer p;
    private int energyOnUse = -1;
    private final boolean upgraded;

    public JackpotAction(AbstractPlayer p, int energyOnUse, boolean upgraded, boolean freeToPlayOnce) {
        this.p = p;
        this.duration = Settings.ACTION_DUR_XFAST;
        this.actionType = AbstractGameAction.ActionType.SPECIAL;
        this.energyOnUse = energyOnUse;
        this.upgraded = upgraded;
        this.freeToPlayOnce = freeToPlayOnce;
    }

    @Override
    public void update() {

        int effect = EnergyPanel.totalCount;
        if (this.energyOnUse != -1)
            effect = this.energyOnUse;
        if (this.p.hasRelic("Chemical X")) {
            effect += 2;
            this.p.getRelic("Chemical X").flash();
        }
        if (this.upgraded)
            effect++;
        if (effect > 0) {
            for (int i = 0; i < effect; i++) {
                AbstractOrb randomorb = AbstractOrb.getRandomOrb(true);
                addToBot(new ChannelAction(randomorb));
            }
            if (!this.freeToPlayOnce)
                this.p.energy.use(EnergyPanel.totalCount);
        }

        for(AbstractOrb orb : p.orbs)
        {
            addToBot(new TriggerSpecificOrbPassiveAction(orb));
            addToBot(new WaitAction(.1F));
        }

        this.isDone = true;
    }
}
