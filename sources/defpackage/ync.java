package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.view.animation.LinearInterpolator;
public final class ync implements Runnable {
    public final byte a;
    public final noc b;

    public ync(noc nocVar, byte b) {
        this.a = b;
        this.b = nocVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = true;
        noc nocVar = this.b;
        switch (b) {
            case 0:
                nocVar.u0.b();
                return;
            case 1:
                nocVar.u0.b();
                return;
            case 2:
                nocVar.u0.b();
                return;
            case 3:
                vnc vncVar = nocVar.a0;
                vncVar.d0 = false;
                vncVar.invalidate();
                return;
            case 4:
                nocVar.u0.b();
                return;
            case 5:
                nocVar.q0 = nocVar.p0;
                nocVar.y();
                return;
            case 6:
                nocVar.s();
                return;
            case 7:
                int[] iArr = new int[2];
                nocVar.f0.getLocationOnScreen(iArr);
                int i = iArr[0];
                int i2 = iArr[1];
                nocVar.e.getLocationOnScreen(iArr);
                nocVar.e.setTranslationX(hl.M(42.0f) + (i - iArr[0]));
                nocVar.e.setTranslationY(hl.M(44.0f) + (i2 - iArr[1]));
                nocVar.h.getLocationOnScreen(iArr);
                nocVar.h.setTranslationX(hl.M(42.0f) + (i - iArr[0]));
                nocVar.h.setTranslationY(hl.M(44.0f) + (i2 - iArr[1]));
                nocVar.f.getLocationOnScreen(iArr);
                nocVar.f.setTranslationX(hl.M(42.0f) + (i - iArr[0]));
                nocVar.f.setTranslationY(hl.M(44.0f) + (i2 - iArr[1]));
                nocVar.n.getLocationOnScreen(iArr);
                nocVar.n.setTranslationX((((nocVar.f0.getWidth() + i) - iArr[0]) - hl.M(49.0f)) - hl.M(60.0f));
                nocVar.n.setTranslationY(hl.M(44.0f) + (i2 - iArr[1]));
                nocVar.n.setAlpha(1.0f);
                nocVar.e.setAlpha(1.0f);
                nocVar.h.setAlpha(1.0f);
                nocVar.f.setAlpha(1.0f);
                nocVar.n.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                nocVar.e.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                nocVar.h.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                nocVar.f.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                return;
            case 8:
                nocVar.u0.b();
                return;
            case 9:
                int i3 = qia.b1;
                if (i3 < 2) {
                    qia.b1 = i3 + 1;
                    SharedPreferences.Editor edit = ef7.e1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", qia.b1);
                    edit.apply();
                    nocVar.O0.setTranslationY(nocVar.O.getY() + hl.M(36.0f));
                    nocVar.O0.w();
                    return;
                }
                return;
            case 10:
                nocVar.u0.b();
                return;
            case 11:
                nocVar.u0.setAlpha(1.0f);
                nocVar.u0.invalidate();
                ValueAnimator a = nocVar.a(true);
                nocVar.I.setAlpha(0.0f);
                nocVar.J.setAlpha(0.0f);
                nocVar.O.setAlpha(0.0f);
                nocVar.Y.setAlpha(0.0f);
                nocVar.j0.setAlpha(0.0f);
                nocVar.h0.setAlpha(0.0f);
                nocVar.i0.setAlpha(0.0f);
                nocVar.L.setAlpha(0.0f);
                nocVar.M0.setAlpha(0.0f);
                nocVar.Z.c0 = true;
                hl.e3(new nnc(nocVar, a, (byte) 4), 32L);
                return;
            case 12:
                nocVar.R0 = false;
                arc arcVar = nocVar.N0;
                if (arcVar == null || !arcVar.W) {
                    z = false;
                }
                if (nocVar.z0 && nocVar.x0 && !nocVar.C0 && !z) {
                    nocVar.K0 = System.currentTimeMillis();
                    nocVar.r(false);
                    nocVar.q0 = nocVar.p0;
                    nocVar.y();
                    return;
                }
                return;
            case 13:
                if (nocVar.p0 == 3) {
                    nocVar.E.b(true, false);
                    zqc zqcVar = nocVar.w;
                    if (!zqcVar.S) {
                        zqcVar.S = true;
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!nocVar.G0 && !nocVar.E0) {
                    nocVar.g();
                    return;
                }
                return;
        }
    }
}
