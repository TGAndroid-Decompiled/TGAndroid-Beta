package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class x4a implements kb9 {
    public final int a;
    public final Context b;
    public final ysb c;
    public final Integer d;
    public final h6a e;

    public x4a(h6a h6aVar, int i, Context context, ysb ysbVar, Integer num) {
        this.e = h6aVar;
        this.a = i;
        this.b = context;
        this.c = ysbVar;
        this.d = num;
    }

    @Override
    public final void g() {
        h6a h6aVar = this.e;
        if (h6aVar.T0 != null) {
            h6aVar.U0 = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(h6aVar.V0, 0.0f);
            ofFloat.addUpdateListener(new w79(this, (byte) 21));
            ofFloat.addListener(new ya9(this, (byte) 8));
            ofFloat.setDuration(150L);
            ofFloat.setInterpolator(q53.f);
            ofFloat.start();
        }
    }

    @Override
    public final boolean mo23h(float f, float f2, int i, View view) {
        h6a h6aVar = this.e;
        int i2 = h6aVar.W;
        int i3 = this.a;
        if (i3 != 11 && i3 != 13 && h6aVar.i1 && (view instanceof q5a)) {
            if (i3 != 1 && i3 != 8) {
                q5a q5aVar = (q5a) view;
                if (q5aVar.e != null && (i3 == 0 || i3 == 12 || i3 == 9 || i3 == 10)) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = q5aVar.w;
                    w4a w4aVar = new w4a(this, this.b, h6aVar.V1, h6aVar, q5aVar, this.c, view, tL_starGiftUnique);
                    h6aVar.Y0 = w4aVar;
                    w4aVar.show();
                    try {
                        view.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    return true;
                }
            } else {
                h6aVar.k();
                try {
                    h6aVar.performHapticFeedback(0);
                } catch (Exception unused2) {
                }
                q5a q5aVar2 = (q5a) view;
                if (!q5aVar2.s && !bgc.h(i2).p()) {
                    gm gmVar = q5aVar2.e;
                    TLRPC.Document document = gmVar.document;
                    if (document == null) {
                        document = vl.e(i2, gmVar.documentId);
                    }
                    h6aVar.o(q5aVar2, Long.valueOf(q5aVar2.e.documentId), document, q5aVar2.w, null);
                    return true;
                }
                h6aVar.T0 = q5aVar2;
                h6aVar.V0 = 0.0f;
                h6aVar.U0 = false;
                if (q5aVar2.s) {
                    h6aVar.setBigReactionAnimatedEmoji(null);
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) ov6.d0(i2).r.get(h6aVar.T0.y.f);
                    if (tL_availableReaction != null) {
                        h6aVar.W0.Z(jq5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, null, 0L, "tgs", h6aVar.T0.y, 0);
                    }
                } else {
                    h6aVar.setBigReactionAnimatedEmoji(new vl(4, i2, h6aVar.T0.e.documentId));
                }
                h6aVar.i0.invalidate();
                h6aVar.l();
                return true;
            }
        }
        return false;
    }

    @Override
    public final void l(float f) {
    }
}
