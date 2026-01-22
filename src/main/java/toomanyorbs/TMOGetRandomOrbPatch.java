package toomanyorbs;

import com.evacipated.cardcrawl.modthespire.lib.*;
import com.evacipated.cardcrawl.modthespire.patcher.PatchingException;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.orbs.*;
import javassist.CannotCompileException;
import javassist.CtBehavior;
import toomanyorbs.orbs.*;
import toomanyorbs.relics.SlotLeverRelic;

import java.util.ArrayList;

@SpirePatch(
        clz= AbstractOrb.class,
        method="getRandomOrb"
)

public class TMOGetRandomOrbPatch
{
    @SpireInsertPatch(
            locator=Locator.class,
            localvars={"orbs"}
    )

    public static void Insert(boolean useCardRng, ArrayList<AbstractOrb> orbs)
    {
        orbs.add(new Disease());
        orbs.add(new Rot());
        orbs.add(new Leech());
        orbs.add(new Circuit());
        orbs.add(new Sharp());
        orbs.add(new Virus());
        orbs.add(new Cloud());
        orbs.add(new Static());
        orbs.add(new RAM());
        orbs.add(new Toxic());

        if(AbstractDungeon.player.hasRelic(SlotLeverRelic.getRelicID()))
        {
            SlotLeverRelic slotRelic = (SlotLeverRelic) AbstractDungeon.player.getRelic(SlotLeverRelic.getRelicID());
            slotRelic.gainedEnergyThisTurn = true;
            slotRelic.flash();
            AbstractDungeon.player.gainEnergy(SlotLeverRelic.ENERGY_GAIN);
        }
    }

    private static class Locator extends SpireInsertLocator {
        public int[] Locate(CtBehavior ctMethodToPatch) throws CannotCompileException, PatchingException {
            Matcher matcher = new Matcher.MethodCallMatcher(ArrayList.class, "add");
            return LineFinder.findInOrder(ctMethodToPatch, matcher);
        }
    }
}