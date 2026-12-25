package defpackage;

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;
public final class vub implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final nvb b;

    public vub(nvb nvbVar, byte b) {
        this.a = b;
        this.b = nvbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        jm8 currentPeerView;
        byte b = this.a;
        nvb nvbVar = this.b;
        switch (b) {
            case 0:
                nvbVar.Y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nvbVar.l();
                bvb bvbVar = nvbVar.s;
                if (bvbVar != null) {
                    bvbVar.invalidate();
                }
                cn6 cn6Var = nvbVar.E0;
                if (cn6Var != null) {
                    cn6Var.F((1.0f - nvbVar.Z) * nvbVar.Y);
                    return;
                }
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nvbVar.Y = floatValue;
                cvb cvbVar = nvbVar.w;
                if (cvbVar != null && floatValue > 0.6f && zu5.c && cvbVar.a) {
                    cvbVar.a(false);
                }
                cn6 cn6Var2 = nvbVar.E0;
                if (cn6Var2 != null) {
                    cn6Var2.F((1.0f - nvbVar.Z) * nvbVar.Y);
                }
                nvbVar.l();
                bvb bvbVar2 = nvbVar.s;
                if (bvbVar2 != null) {
                    bvbVar2.invalidate();
                    return;
                }
                return;
            case 2:
                nvbVar.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nvbVar.h0 = Utilities.i(nvbVar.d0 / cn.M(200.0f), 1.0f, 0.0f);
                dvb dvbVar = nvbVar.r0;
                if (dvbVar == null) {
                    currentPeerView = null;
                } else {
                    currentPeerView = dvbVar.getCurrentPeerView();
                }
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                    return;
                }
                return;
            default:
                nvbVar.i0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nvbVar.w.invalidate();
                return;
        }
    }
}
