package toomanyorbs;

import com.evacipated.cardcrawl.modthespire.lib.*;
import com.evacipated.cardcrawl.modthespire.patcher.PatchingException;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.blue.*;
import com.megacrit.cardcrawl.characters.Defect;
import com.megacrit.cardcrawl.helpers.CardLibrary;
import com.megacrit.cardcrawl.helpers.ModHelper;
import javassist.CannotCompileException;
import javassist.CtBehavior;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;


@SpirePatch(
        clz= Defect.class,
        method="getCardPool"
)

public class TMOGetCardPoolPatch
{
    public static ArrayList<AbstractCard> Postfix(ArrayList<AbstractCard> __result, Defect __instance)
    {
        HashSet<String> cardsToRemove = new HashSet<String>();

        cardsToRemove.add(SweepingBeam.ID);
        cardsToRemove.add(Rebound.ID);
        cardsToRemove.add(BeamCell.ID);
        cardsToRemove.add(GoForTheEyes.ID);
        cardsToRemove.add(Barrage.ID);
        cardsToRemove.add(Stack.ID);

        cardsToRemove.add(Blizzard.ID);
        cardsToRemove.add(RipAndTear.ID);
        cardsToRemove.add(HelloWorld.ID);
        cardsToRemove.add(DoomAndGloom.ID);
        cardsToRemove.add(Reprogram.ID);
        cardsToRemove.add(Melter.ID);

        cardsToRemove.add(Rainbow.ID);
        cardsToRemove.add(ThunderStrike.ID);
        cardsToRemove.add(MachineLearning.ID);
        cardsToRemove.add(CoreSurge.ID);

        __result.removeIf(c -> cardsToRemove.contains(c.cardID));

        return __result;
    }
}