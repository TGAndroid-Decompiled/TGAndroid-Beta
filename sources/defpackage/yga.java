package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class yga implements sm9 {
    public final int a;
    public final Context b;
    public final f6c c;
    public final Integer d;
    public final iia e;

    public yga(iia iiaVar, int i, Context context, f6c f6cVar, Integer num) {
        this.e = iiaVar;
        this.a = i;
        this.b = context;
        this.c = f6cVar;
        this.d = num;
    }

    @Override
    public final void e() {
        iia iiaVar = this.e;
        if (iiaVar.W0 != null) {
            iiaVar.X0 = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(iiaVar.Y0, 0.0f);
            ofFloat.addUpdateListener(new v79(this, (byte) 29));
            ofFloat.addListener(new t79(this, (byte) 15));
            ofFloat.setDuration(150L);
            ofFloat.setInterpolator(i83.f);
            ofFloat.start();
        }
    }

    @Override
    public final boolean mo9f(float f, float f2, int i, View view) {
        iia iiaVar = this.e;
        int i2 = iiaVar.c0;
        int i3 = this.a;
        if (i3 != 11 && i3 != 13 && iiaVar.l1 && (view instanceof rha)) {
            if (i3 != 1 && i3 != 8) {
                rha rhaVar = (rha) view;
                if (rhaVar.e != null && (i3 == 0 || i3 == 12 || i3 == 9 || i3 == 10)) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = rhaVar.s;
                    xga xgaVar = new xga(this, this.b, iiaVar.Y1, iiaVar, rhaVar, this.c, view, tL_starGiftUnique);
                    iiaVar.b1 = xgaVar;
                    xgaVar.show();
                    try {
                        view.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    return true;
                }
            } else {
                iiaVar.j();
                try {
                    iiaVar.performHapticFeedback(0);
                } catch (Exception unused2) {
                }
                rha rhaVar2 = (rha) view;
                if (!rhaVar2.r && !ztc.h(i2).p()) {
                    cn cnVar = rhaVar2.e;
                    TLRPC.Document document = cnVar.document;
                    if (document == null) {
                        document = rm.e(i2, cnVar.documentId);
                    }
                    iiaVar.n(rhaVar2, Long.valueOf(rhaVar2.e.documentId), document, rhaVar2.s, null);
                    return true;
                }
                iiaVar.W0 = rhaVar2;
                iiaVar.Y0 = 0.0f;
                iiaVar.X0 = false;
                if (rhaVar2.r) {
                    iiaVar.setBigReactionAnimatedEmoji(null);
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) l47.d0(i2).r.get(iiaVar.W0.x.f);
                    if (tL_availableReaction != null) {
                        iiaVar.Z0.Y(qy5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, null, 0L, "tgs", iiaVar.W0.x, 0);
                    }
                } else {
                    iiaVar.setBigReactionAnimatedEmoji(new rm(4, i2, iiaVar.W0.e.documentId));
                }
                iiaVar.l0.invalidate();
                iiaVar.k();
                return true;
            }
        }
        return false;
    }

    @Override
    public final void j(float f) {
    }
}
