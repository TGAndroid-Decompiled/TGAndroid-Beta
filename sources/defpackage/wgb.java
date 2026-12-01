package defpackage;

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;
public final class wgb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ohb b;

    public wgb(ohb ohbVar, byte b) {
        this.a = b;
        this.b = ohbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ya8 currentPeerView;
        byte b = this.a;
        ohb ohbVar = this.b;
        switch (b) {
            case 0:
                ohbVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ohbVar.l();
                chb chbVar = ohbVar.s;
                if (chbVar != null) {
                    chbVar.invalidate();
                }
                cd6 cd6Var = ohbVar.B0;
                if (cd6Var != null) {
                    cd6Var.F((1.0f - ohbVar.W) * ohbVar.V);
                    return;
                }
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ohbVar.V = floatValue;
                dhb dhbVar = ohbVar.w;
                if (dhbVar != null && floatValue > 0.6f && sl5.c && dhbVar.a) {
                    dhbVar.a(false);
                }
                cd6 cd6Var2 = ohbVar.B0;
                if (cd6Var2 != null) {
                    cd6Var2.F((1.0f - ohbVar.W) * ohbVar.V);
                }
                ohbVar.l();
                chb chbVar2 = ohbVar.s;
                if (chbVar2 != null) {
                    chbVar2.invalidate();
                    return;
                }
                return;
            case 2:
                ohbVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ohbVar.e0 = Utilities.i(ohbVar.a0 / gl.M(200.0f), 1.0f, 0.0f);
                ehb ehbVar = ohbVar.o0;
                if (ehbVar == null) {
                    currentPeerView = null;
                } else {
                    currentPeerView = ehbVar.getCurrentPeerView();
                }
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                    return;
                }
                return;
            default:
                ohbVar.f0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ohbVar.w.invalidate();
                return;
        }
    }
}
