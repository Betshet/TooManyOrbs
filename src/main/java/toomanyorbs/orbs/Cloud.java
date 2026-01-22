package toomanyorbs.orbs;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;
import com.evacipated.cardcrawl.mod.stslib.actions.common.AutoplayCardAction;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.animations.VFXAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.actions.common.ExhaustAction;
import com.megacrit.cardcrawl.actions.common.ExhaustSpecificCardAction;
import com.megacrit.cardcrawl.actions.defect.ChannelAction;
import com.megacrit.cardcrawl.actions.defect.RedoAction;
import com.megacrit.cardcrawl.actions.utility.NewQueueCardAction;
import com.megacrit.cardcrawl.actions.utility.QueueCardAction;
import com.megacrit.cardcrawl.actions.utility.WaitAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.OrbStrings;
import com.megacrit.cardcrawl.powers.LockOnPower;
import com.megacrit.cardcrawl.vfx.cardManip.ShowCardBrieflyEffect;
import com.megacrit.cardcrawl.vfx.combat.OrbFlareEffect;

import java.util.ArrayList;

import static toomanyorbs.TooManyOrbs.*;

public class Cloud extends BaseOrb {

    public static final String ORB_ID = makeID("Cloud");
    private static final OrbStrings orbString = CardCrawlGame.languagePack.getOrbString(ORB_ID);
    public static final String[] DESC = orbString.DESCRIPTION;

    public AbstractCard exhaustedCard = null;
    ArrayList<AbstractCard> playableCards;

    public Cloud()
    {
        this.ID = ORB_ID;
        this.img = ORB_CLOUD;
        this.name = orbString.NAME;
        this.baseEvokeAmount = 1;
        this.evokeAmount = this.baseEvokeAmount;
        this.basePassiveAmount = 1;
        this.passiveAmount = this.basePassiveAmount;
        updateDescription();
        this.channelAnimTimer = 0.5F;
        this.playableCards = new ArrayList<>();
    }

    @Override
    public void updateDescription() {
        if( exhaustedCard != null)
        {
            this.description = DESC[0] + exhaustedCard.name;
        }
        else
        {
            this.description = DESC[0] + "None";
        }
    }

    @Override
    public void onChannel() {
        playableCards.clear();

        for (AbstractCard card : AbstractDungeon.player.hand.group)
        {
            if(card.cost != -2 && card.type != AbstractCard.CardType.STATUS && card.type != AbstractCard.CardType.CURSE)
            {
                playableCards.add(card);
            }
        }

        float speedTime = 0.6F / (float) AbstractDungeon.player.orbs.size();
        if (Settings.FAST_MODE)
            speedTime = 0.0F;

        AbstractDungeon.actionManager.addToTop(new VFXAction(new OrbFlareEffect(this, OrbFlareEffect.OrbFlareColor.PLASMA), speedTime));

        if(!playableCards.isEmpty()) {
            exhaustedCard = playableCards.get(AbstractDungeon.cardRng.random(playableCards.size() - 1));

            AbstractDungeon.actionManager.addToTop(
                    new ExhaustSpecificCardAction(exhaustedCard, AbstractDungeon.player.hand)
            );
        }

        updateDescription();
    }

    @Override
    public void onEvoke() {

        if(exhaustedCard == null) return;
        exhaustedCard.setCostForTurn(0);

        ArrayList<AbstractGameAction> tempActionList = new ArrayList<>(AbstractDungeon.actionManager.actions);
        AbstractDungeon.actionManager.actions.clear();

        for(AbstractGameAction action : tempActionList)
        {
            if(action instanceof ChannelAction)
            {
                AbstractDungeon.actionManager.actions.add(action);
            }
        }

        float x1 = .45F * (float)Settings.WIDTH;
        float x2 = .55F * (float)Settings.WIDTH;
        float y = .6F * (float)Settings.HEIGHT;


        exhaustedCard.use(AbstractDungeon.player,AbstractDungeon.getRandomMonster());
        AbstractDungeon.effectList.add(new ShowCardBrieflyEffect(
                exhaustedCard.makeStatEquivalentCopy(), x1, y));

        AbstractDungeon.actionManager.addToBottom(new WaitAction(.1F));

        exhaustedCard.use(AbstractDungeon.player,AbstractDungeon.getRandomMonster());
        AbstractDungeon.effectList.add(new ShowCardBrieflyEffect(
                exhaustedCard.makeStatEquivalentCopy(), x2, y));

        AbstractDungeon.actionManager.actions.addAll(tempActionList);
    }

    @Override
    protected void renderText(SpriteBatch sb) {

    }
}
