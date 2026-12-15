package defpackage;

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;
public final class ylb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final qmb b;

    public ylb(qmb qmbVar, byte b) {
        this.a = b;
        this.b = qmbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ff8 currentPeerView;
        byte b = this.a;
        qmb qmbVar = this.b;
        switch (b) {
            case 0:
                qmbVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qmbVar.l();
                emb embVar = qmbVar.s;
                if (embVar != null) {
                    embVar.invalidate();
                }
                qg6 qg6Var = qmbVar.B0;
                if (qg6Var != null) {
                    qg6Var.F((1.0f - qmbVar.W) * qmbVar.V);
                    return;
                }
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qmbVar.V = floatValue;
                fmb fmbVar = qmbVar.w;
                if (fmbVar != null && floatValue > 0.6f && cp5.c && fmbVar.a) {
                    fmbVar.a(false);
                }
                qg6 qg6Var2 = qmbVar.B0;
                if (qg6Var2 != null) {
                    qg6Var2.F((1.0f - qmbVar.W) * qmbVar.V);
                }
                qmbVar.l();
                emb embVar2 = qmbVar.s;
                if (embVar2 != null) {
                    embVar2.invalidate();
                    return;
                }
                return;
            case 2:
                qmbVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qmbVar.e0 = Utilities.i(qmbVar.a0 / bm.M(200.0f), 1.0f, 0.0f);
                gmb gmbVar = qmbVar.o0;
                if (gmbVar == null) {
                    currentPeerView = null;
                } else {
                    currentPeerView = gmbVar.getCurrentPeerView();
                }
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                    return;
                }
                return;
            default:
                qmbVar.f0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qmbVar.w.invalidate();
                return;
        }
    }
}
