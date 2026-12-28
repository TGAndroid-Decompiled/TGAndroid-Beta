package defpackage;

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;
public final class yjb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final qkb b;

    public yjb(qkb qkbVar, byte b) {
        this.a = b;
        this.b = qkbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        bf8 currentPeerView;
        byte b = this.a;
        qkb qkbVar = this.b;
        switch (b) {
            case 0:
                qkbVar.Y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qkbVar.l();
                ekb ekbVar = qkbVar.s;
                if (ekbVar != null) {
                    ekbVar.invalidate();
                }
                sg6 sg6Var = qkbVar.E0;
                if (sg6Var != null) {
                    sg6Var.F((1.0f - qkbVar.Z) * qkbVar.Y);
                    return;
                }
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qkbVar.Y = floatValue;
                fkb fkbVar = qkbVar.w;
                if (fkbVar != null && floatValue > 0.6f && fp5.c && fkbVar.a) {
                    fkbVar.a(false);
                }
                sg6 sg6Var2 = qkbVar.E0;
                if (sg6Var2 != null) {
                    sg6Var2.F((1.0f - qkbVar.Z) * qkbVar.Y);
                }
                qkbVar.l();
                ekb ekbVar2 = qkbVar.s;
                if (ekbVar2 != null) {
                    ekbVar2.invalidate();
                    return;
                }
                return;
            case 2:
                qkbVar.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qkbVar.h0 = Utilities.i(qkbVar.d0 / nm.M(200.0f), 1.0f, 0.0f);
                gkb gkbVar = qkbVar.r0;
                if (gkbVar == null) {
                    currentPeerView = null;
                } else {
                    currentPeerView = gkbVar.getCurrentPeerView();
                }
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                    return;
                }
                return;
            default:
                qkbVar.i0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qkbVar.w.invalidate();
                return;
        }
    }
}
