package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class wsc extends AnimatorListenerAdapter {
    public final byte a;
    public final htc b;

    public wsc(htc htcVar, byte b) {
        this.a = b;
        this.b = htcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        htc htcVar = this.b;
        switch (b) {
            case 0:
                View[] viewArr = htcVar.e;
                View[] viewArr2 = htcVar.e;
                if (viewArr[1] != null) {
                    htcVar.G();
                    htcVar.h.put(htcVar.f[1], viewArr2[1]);
                    htcVar.removeView(viewArr2[1]);
                    htcVar.F(viewArr2[0], 0.0f);
                    viewArr2[1] = null;
                }
                htcVar.T = null;
                htcVar.x(true);
                xsc xscVar = htcVar.N;
                if (xscVar != null) {
                    xscVar.w.invalidate();
                    htcVar.N.w.m1();
                    htcVar.N.invalidate();
                }
                htcVar.t();
                htcVar.K.e();
                return;
            case 1:
                htcVar.x = null;
                View[] viewArr3 = htcVar.e;
                if (viewArr3[1] != null) {
                    if (!htcVar.G) {
                        htcVar.G();
                    }
                    htcVar.h.put(htcVar.f[1], viewArr3[1]);
                    htcVar.removeView(viewArr3[1]);
                    viewArr3[1].setVisibility(8);
                    viewArr3[1] = null;
                }
                htcVar.y = false;
                htcVar.J = false;
                xsc xscVar2 = htcVar.N;
                if (xscVar2 != null) {
                    xscVar2.setEnabled(true);
                }
                htcVar.x(false);
                htcVar.t();
                htcVar.K.e();
                return;
            case 2:
                htcVar.x = null;
                View[] viewArr4 = htcVar.e;
                View view = viewArr4[1];
                if (view != null) {
                    htcVar.removeView(view);
                    viewArr4[1] = null;
                }
                htcVar.y = false;
                xsc xscVar3 = htcVar.N;
                if (xscVar3 != null) {
                    xscVar3.setEnabled(true);
                    xsc xscVar4 = htcVar.N;
                    xscVar4.K = false;
                    xscVar4.a = 1.0f;
                    xscVar4.w.m1();
                    htcVar.N.invalidate();
                    return;
                }
                return;
            default:
                htcVar.x = null;
                View[] viewArr5 = htcVar.e;
                if (viewArr5[1] != null) {
                    if (!htcVar.G) {
                        htcVar.G();
                    }
                    htcVar.h.put(htcVar.f[1], viewArr5[1]);
                    htcVar.removeView(viewArr5[1]);
                    viewArr5[1].setVisibility(8);
                    viewArr5[1] = null;
                }
                htcVar.y = false;
                htcVar.J = false;
                xsc xscVar5 = htcVar.N;
                if (xscVar5 != null) {
                    xscVar5.setEnabled(true);
                }
                htcVar.x(false);
                htcVar.t();
                htcVar.K.e();
                return;
        }
    }
}
