package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class y4a implements lb9 {
    public final int a;
    public final Context b;
    public final atb c;
    public final Integer d;
    public final i6a e;

    public y4a(i6a i6aVar, int i, Context context, atb atbVar, Integer num) {
        this.e = i6aVar;
        this.a = i;
        this.b = context;
        this.c = atbVar;
        this.d = num;
    }

    @Override
    public final void g() {
        i6a i6aVar = this.e;
        if (i6aVar.T0 != null) {
            i6aVar.U0 = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(i6aVar.V0, 0.0f);
            ofFloat.addUpdateListener(new x79(this, (byte) 21));
            ofFloat.addListener(new za9(this, (byte) 8));
            ofFloat.setDuration(150L);
            ofFloat.setInterpolator(q53.f);
            ofFloat.start();
        }
    }

    @Override
    public final boolean mo23h(float f, float f2, int i, View view) {
        i6a i6aVar = this.e;
        int i2 = i6aVar.W;
        int i3 = this.a;
        if (i3 != 11 && i3 != 13 && i6aVar.i1 && (view instanceof r5a)) {
            if (i3 != 1 && i3 != 8) {
                r5a r5aVar = (r5a) view;
                if (r5aVar.e != null && (i3 == 0 || i3 == 12 || i3 == 9 || i3 == 10)) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = r5aVar.w;
                    x4a x4aVar = new x4a(this, this.b, i6aVar.V1, i6aVar, r5aVar, this.c, view, tL_starGiftUnique);
                    i6aVar.Y0 = x4aVar;
                    x4aVar.show();
                    try {
                        view.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    return true;
                }
            } else {
                i6aVar.k();
                try {
                    i6aVar.performHapticFeedback(0);
                } catch (Exception unused2) {
                }
                r5a r5aVar2 = (r5a) view;
                if (!r5aVar2.s && !dgc.h(i2).p()) {
                    gm gmVar = r5aVar2.e;
                    TLRPC.Document document = gmVar.document;
                    if (document == null) {
                        document = vl.e(i2, gmVar.documentId);
                    }
                    i6aVar.o(r5aVar2, Long.valueOf(r5aVar2.e.documentId), document, r5aVar2.w, null);
                    return true;
                }
                i6aVar.T0 = r5aVar2;
                i6aVar.V0 = 0.0f;
                i6aVar.U0 = false;
                if (r5aVar2.s) {
                    i6aVar.setBigReactionAnimatedEmoji(null);
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) nv6.d0(i2).r.get(i6aVar.T0.y.f);
                    if (tL_availableReaction != null) {
                        i6aVar.W0.Z(iq5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, null, 0L, "tgs", i6aVar.T0.y, 0);
                    }
                } else {
                    i6aVar.setBigReactionAnimatedEmoji(new vl(4, i2, i6aVar.T0.e.documentId));
                }
                i6aVar.i0.invalidate();
                i6aVar.l();
                return true;
            }
        }
        return false;
    }

    @Override
    public final void l(float f) {
    }
}
