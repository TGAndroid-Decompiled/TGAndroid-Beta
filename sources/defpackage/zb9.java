package defpackage;

import android.graphics.Paint;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public abstract class zb9 {
    public static void a(TLRPC.TL_availableReaction tL_availableReaction, LinkedHashMap linkedHashMap, ArrayList arrayList, SpannableStringBuilder spannableStringBuilder, ka2 ka2Var, Paint.FontMetricsInt fontMetricsInt) {
        TLRPC.Document document = tL_availableReaction.activate_animation;
        long j = document.id;
        um e = e(document, Long.valueOf(j), fontMetricsInt);
        linkedHashMap.put(Long.valueOf(j), e);
        arrayList.add(Long.valueOf(j));
        SpannableString spannableString = new SpannableString(tL_availableReaction.reaction);
        spannableString.setSpan(e, 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        if (ka2Var != null) {
            ka2Var.x(Long.valueOf(j), false);
        }
    }

    public static void b(TLRPC.Reaction reaction, TLRPC.Reaction reaction2, TL_stories.StoryViews storyViews) {
        if (storyViews != null) {
            int i = 0;
            boolean z = false;
            while (i < storyViews.reactions.size()) {
                TLRPC.ReactionCount reactionCount = storyViews.reactions.get(i);
                if (reaction != null && d(reactionCount.reaction, reaction)) {
                    int i2 = reactionCount.count - 1;
                    reactionCount.count = i2;
                    if (i2 <= 0) {
                        storyViews.reactions.remove(i);
                        i--;
                        i++;
                    }
                }
                if (reaction2 != null && d(reactionCount.reaction, reaction2)) {
                    reactionCount.count++;
                    z = true;
                }
                i++;
            }
            if (!z) {
                TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                tL_reactionCount.count = 1;
                tL_reactionCount.reaction = reaction2;
                storyViews.reactions.add(tL_reactionCount);
            }
        }
    }

    public static boolean c(TLRPC.Reaction reaction, wb9 wb9Var) {
        if ((reaction instanceof TLRPC.TL_reactionEmoji) && wb9Var.g == 0 && TextUtils.equals(((TLRPC.TL_reactionEmoji) reaction).emoticon, wb9Var.f)) {
            return true;
        }
        if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
            long j = wb9Var.g;
            if (j != 0 && ((TLRPC.TL_reactionCustomEmoji) reaction).document_id == j) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean d(TLRPC.Reaction reaction, TLRPC.Reaction reaction2) {
        if ((reaction instanceof TLRPC.TL_reactionEmoji) && (reaction2 instanceof TLRPC.TL_reactionEmoji) && TextUtils.equals(((TLRPC.TL_reactionEmoji) reaction).emoticon, ((TLRPC.TL_reactionEmoji) reaction2).emoticon)) {
            return true;
        }
        if ((reaction instanceof TLRPC.TL_reactionCustomEmoji) && (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) && ((TLRPC.TL_reactionCustomEmoji) reaction).document_id == ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id) {
            return true;
        }
        return false;
    }

    public static um e(TLRPC.Document document, Long l, Paint.FontMetricsInt fontMetricsInt) {
        um umVar;
        if (document != null) {
            umVar = new um(document.id, 1.0f, fontMetricsInt);
            umVar.document = document;
        } else {
            umVar = new um(l.longValue(), 1.0f, fontMetricsInt);
        }
        umVar.cacheType = jm.f();
        return umVar;
    }

    public static void f(long j, int i, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus) {
        e Q = LaunchActivity.Q();
        if (Q != null && tL_premium_boostsStatus != null) {
            z86 z86Var = new z86(21, uic.t0, Q.getResourceProvider(), Q.getContext(), Q);
            z86Var.I2 = i;
            z86Var.l1(tL_premium_boostsStatus, true);
            z86Var.n1(j);
            z86Var.H2 = new yb9(Q, j);
            z86Var.show();
        }
    }
}
