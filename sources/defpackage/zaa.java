package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class zaa implements sh9 {
    public final int a;
    public final Context b;
    public final k0c c;
    public final Integer d;
    public final jca e;

    public zaa(jca jcaVar, int i, Context context, k0c k0cVar, Integer num) {
        this.e = jcaVar;
        this.a = i;
        this.b = context;
        this.c = k0cVar;
        this.d = num;
    }

    @Override
    public final boolean mo14f(float f, float f2, int i, View view) {
        jca jcaVar = this.e;
        int i2 = jcaVar.W;
        int i3 = this.a;
        if (i3 != 11 && i3 != 13 && jcaVar.i1 && (view instanceof sba)) {
            if (i3 != 1 && i3 != 8) {
                sba sbaVar = (sba) view;
                if (sbaVar.e != null && (i3 == 0 || i3 == 12 || i3 == 9 || i3 == 10)) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = sbaVar.s;
                    yaa yaaVar = new yaa(this, this.b, jcaVar.V1, jcaVar, sbaVar, this.c, view, tL_starGiftUnique);
                    jcaVar.Y0 = yaaVar;
                    yaaVar.show();
                    try {
                        view.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    return true;
                }
            } else {
                jcaVar.j();
                try {
                    jcaVar.performHapticFeedback(0);
                } catch (Exception unused2) {
                }
                sba sbaVar2 = (sba) view;
                if (!sbaVar2.r && !znc.h(i2).p()) {
                    bn bnVar = sbaVar2.e;
                    TLRPC.Document document = bnVar.document;
                    if (document == null) {
                        document = qm.e(i2, bnVar.documentId);
                    }
                    jcaVar.n(sbaVar2, Long.valueOf(sbaVar2.e.documentId), document, sbaVar2.s, null);
                    return true;
                }
                jcaVar.T0 = sbaVar2;
                jcaVar.V0 = 0.0f;
                jcaVar.U0 = false;
                if (sbaVar2.r) {
                    jcaVar.setBigReactionAnimatedEmoji(null);
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) uz6.e0(i2).r.get(jcaVar.T0.x.f);
                    if (tL_availableReaction != null) {
                        jcaVar.W0.X(gu5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, null, 0L, "tgs", jcaVar.T0.x, 0);
                    }
                } else {
                    jcaVar.setBigReactionAnimatedEmoji(new qm(4, i2, jcaVar.T0.e.documentId));
                }
                jcaVar.i0.invalidate();
                jcaVar.k();
                return true;
            }
        }
        return false;
    }

    @Override
    public final void g() {
        jca jcaVar = this.e;
        if (jcaVar.T0 != null) {
            jcaVar.U0 = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(jcaVar.V0, 0.0f);
            ofFloat.addUpdateListener(new s39(this, (byte) 28));
            ofFloat.addListener(new o29(this, (byte) 15));
            ofFloat.setDuration(150L);
            ofFloat.setInterpolator(a73.f);
            ofFloat.start();
        }
    }

    @Override
    public final void m(float f) {
    }
}
