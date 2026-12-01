package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.view.animation.LinearInterpolator;
public final class zoc implements Runnable {
    public final byte a;
    public final ppc b;

    public zoc(ppc ppcVar, byte b) {
        this.a = b;
        this.b = ppcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = true;
        ppc ppcVar = this.b;
        switch (b) {
            case 0:
                ppcVar.u0.b();
                return;
            case 1:
                ppcVar.u0.b();
                return;
            case 2:
                ppcVar.u0.b();
                return;
            case 3:
                woc wocVar = ppcVar.a0;
                wocVar.d0 = false;
                wocVar.invalidate();
                return;
            case 4:
                ppcVar.u0.b();
                return;
            case 5:
                ppcVar.q0 = ppcVar.p0;
                ppcVar.y();
                return;
            case 6:
                ppcVar.s();
                return;
            case 7:
                int[] iArr = new int[2];
                ppcVar.f0.getLocationOnScreen(iArr);
                int i = iArr[0];
                int i2 = iArr[1];
                ppcVar.e.getLocationOnScreen(iArr);
                ppcVar.e.setTranslationX(gl.M(42.0f) + (i - iArr[0]));
                ppcVar.e.setTranslationY(gl.M(44.0f) + (i2 - iArr[1]));
                ppcVar.h.getLocationOnScreen(iArr);
                ppcVar.h.setTranslationX(gl.M(42.0f) + (i - iArr[0]));
                ppcVar.h.setTranslationY(gl.M(44.0f) + (i2 - iArr[1]));
                ppcVar.f.getLocationOnScreen(iArr);
                ppcVar.f.setTranslationX(gl.M(42.0f) + (i - iArr[0]));
                ppcVar.f.setTranslationY(gl.M(44.0f) + (i2 - iArr[1]));
                ppcVar.n.getLocationOnScreen(iArr);
                ppcVar.n.setTranslationX((((ppcVar.f0.getWidth() + i) - iArr[0]) - gl.M(49.0f)) - gl.M(60.0f));
                ppcVar.n.setTranslationY(gl.M(44.0f) + (i2 - iArr[1]));
                ppcVar.n.setAlpha(1.0f);
                ppcVar.e.setAlpha(1.0f);
                ppcVar.h.setAlpha(1.0f);
                ppcVar.f.setAlpha(1.0f);
                ppcVar.n.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                ppcVar.e.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                ppcVar.h.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                ppcVar.f.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                return;
            case 8:
                ppcVar.u0.b();
                return;
            case 9:
                int i3 = sja.b1;
                if (i3 < 2) {
                    sja.b1 = i3 + 1;
                    SharedPreferences.Editor edit = fg7.e1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", sja.b1);
                    edit.apply();
                    ppcVar.O0.setTranslationY(ppcVar.O.getY() + gl.M(36.0f));
                    ppcVar.O0.w();
                    return;
                }
                return;
            case 10:
                ppcVar.u0.b();
                return;
            case 11:
                ppcVar.u0.setAlpha(1.0f);
                ppcVar.u0.invalidate();
                ValueAnimator a = ppcVar.a(true);
                ppcVar.I.setAlpha(0.0f);
                ppcVar.J.setAlpha(0.0f);
                ppcVar.O.setAlpha(0.0f);
                ppcVar.Y.setAlpha(0.0f);
                ppcVar.j0.setAlpha(0.0f);
                ppcVar.h0.setAlpha(0.0f);
                ppcVar.i0.setAlpha(0.0f);
                ppcVar.L.setAlpha(0.0f);
                ppcVar.M0.setAlpha(0.0f);
                ppcVar.Z.c0 = true;
                gl.e3(new ooc(ppcVar, a, (byte) 4), 32L);
                return;
            case 12:
                ppcVar.R0 = false;
                asc ascVar = ppcVar.N0;
                if (ascVar == null || !ascVar.W) {
                    z = false;
                }
                if (ppcVar.z0 && ppcVar.x0 && !ppcVar.C0 && !z) {
                    ppcVar.K0 = System.currentTimeMillis();
                    ppcVar.r(false);
                    ppcVar.q0 = ppcVar.p0;
                    ppcVar.y();
                    return;
                }
                return;
            case 13:
                if (ppcVar.p0 == 3) {
                    ppcVar.E.b(true, false);
                    zrc zrcVar = ppcVar.w;
                    if (!zrcVar.S) {
                        zrcVar.S = true;
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!ppcVar.G0 && !ppcVar.E0) {
                    ppcVar.g();
                    return;
                }
                return;
        }
    }
}
