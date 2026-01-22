package toomanyorbs;

import com.evacipated.cardcrawl.modthespire.lib.*;
import com.evacipated.cardcrawl.modthespire.patcher.PatchingException;
import com.megacrit.cardcrawl.actions.defect.ChannelAction;
import com.megacrit.cardcrawl.actions.defect.RedoAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.orbs.AbstractOrb;
import javassist.CannotCompileException;
import javassist.CtBehavior;
import javassist.expr.ExprEditor;
import javassist.expr.MethodCall;
import javassist.expr.NewExpr;
import toomanyorbs.orbs.BaseOrb;

import java.nio.channels.Channel;

@SpirePatch(
        clz= RedoAction.class,
        method="update"
)

public class TMORecursionPatch
{
    @SpireInstrumentPatch
    public static ExprEditor changeRecursion()
    {
        return new ExprEditor() {
            public void edit(NewExpr e) throws CannotCompileException {
                if (e.getClassName().equals(ChannelAction.class.getName()))
                    e.replace("{ $_ = $proceed($1, true); }");
            }
        };
    }
}