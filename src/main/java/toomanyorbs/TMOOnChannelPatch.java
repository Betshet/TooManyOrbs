package toomanyorbs;

import com.badlogic.gdx.utils.compression.lzma.Base;
import com.evacipated.cardcrawl.modthespire.lib.*;
import com.evacipated.cardcrawl.modthespire.patcher.PatchingException;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.orbs.AbstractOrb;
import javassist.CannotCompileException;
import javassist.CtBehavior;
import toomanyorbs.orbs.*;

import java.util.ArrayList;

@SpirePatch(
        clz= AbstractPlayer.class,
        method="channelOrb"
)

public class TMOOnChannelPatch
{
    @SpireInsertPatch(
            locator=Locator.class,
            localvars={"orbToSet"}
    )

    public static void Insert(AbstractOrb orbToSet)
    {
        if (orbToSet instanceof BaseOrb) {
            ((BaseOrb) orbToSet).onChannel();
        }
    }

    private static class Locator extends SpireInsertLocator {
        public int[] Locate(CtBehavior ctMethodToPatch) throws CannotCompileException, PatchingException {
            Matcher matcher = new Matcher.MethodCallMatcher(AbstractOrb.class, "playChannelSFX");
            return LineFinder.findInOrder(ctMethodToPatch, matcher);
        }
    }
}