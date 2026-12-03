package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.view.animation.LinearInterpolator;
public final class zpc implements Runnable {
    public final byte a;
    public final pqc b;

    public zpc(pqc pqcVar, byte b) {
        this.a = b;
        this.b = pqcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = true;
        pqc pqcVar = this.b;
        switch (b) {
            case 0:
                pqcVar.u0.b();
                return;
            case 1:
                pqcVar.u0.b();
                return;
            case 2:
                pqcVar.u0.b();
                return;
            case 3:
                wpc wpcVar = pqcVar.a0;
                wpcVar.d0 = false;
                wpcVar.invalidate();
                return;
            case 4:
                pqcVar.u0.b();
                return;
            case 5:
                pqcVar.q0 = pqcVar.p0;
                pqcVar.y();
                return;
            case 6:
                pqcVar.s();
                return;
            case 7:
                int[] iArr = new int[2];
                pqcVar.f0.getLocationOnScreen(iArr);
                int i = iArr[0];
                int i2 = iArr[1];
                pqcVar.e.getLocationOnScreen(iArr);
                pqcVar.e.setTranslationX(ol.M(42.0f) + (i - iArr[0]));
                pqcVar.e.setTranslationY(ol.M(44.0f) + (i2 - iArr[1]));
                pqcVar.h.getLocationOnScreen(iArr);
                pqcVar.h.setTranslationX(ol.M(42.0f) + (i - iArr[0]));
                pqcVar.h.setTranslationY(ol.M(44.0f) + (i2 - iArr[1]));
                pqcVar.f.getLocationOnScreen(iArr);
                pqcVar.f.setTranslationX(ol.M(42.0f) + (i - iArr[0]));
                pqcVar.f.setTranslationY(ol.M(44.0f) + (i2 - iArr[1]));
                pqcVar.n.getLocationOnScreen(iArr);
                pqcVar.n.setTranslationX((((pqcVar.f0.getWidth() + i) - iArr[0]) - ol.M(49.0f)) - ol.M(60.0f));
                pqcVar.n.setTranslationY(ol.M(44.0f) + (i2 - iArr[1]));
                pqcVar.n.setAlpha(1.0f);
                pqcVar.e.setAlpha(1.0f);
                pqcVar.h.setAlpha(1.0f);
                pqcVar.f.setAlpha(1.0f);
                pqcVar.n.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                pqcVar.e.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                pqcVar.h.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                pqcVar.f.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                return;
            case 8:
                pqcVar.u0.b();
                return;
            case 9:
                int i3 = lka.a1;
                if (i3 < 2) {
                    lka.a1 = i3 + 1;
                    SharedPreferences.Editor edit = yg7.e1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", lka.a1);
                    edit.apply();
                    pqcVar.O0.setTranslationY(pqcVar.O.getY() + ol.M(36.0f));
                    pqcVar.O0.w();
                    return;
                }
                return;
            case 10:
                pqcVar.u0.b();
                return;
            case 11:
                pqcVar.u0.setAlpha(1.0f);
                pqcVar.u0.invalidate();
                ValueAnimator a = pqcVar.a(true);
                pqcVar.I.setAlpha(0.0f);
                pqcVar.J.setAlpha(0.0f);
                pqcVar.O.setAlpha(0.0f);
                pqcVar.Y.setAlpha(0.0f);
                pqcVar.j0.setAlpha(0.0f);
                pqcVar.h0.setAlpha(0.0f);
                pqcVar.i0.setAlpha(0.0f);
                pqcVar.L.setAlpha(0.0f);
                pqcVar.M0.setAlpha(0.0f);
                pqcVar.Z.c0 = true;
                ol.e3(new imc(pqcVar, a, (byte) 5), 32L);
                return;
            case 12:
                pqcVar.R0 = false;
                zsc zscVar = pqcVar.N0;
                if (zscVar == null || !zscVar.W) {
                    z = false;
                }
                if (pqcVar.z0 && pqcVar.x0 && !pqcVar.C0 && !z) {
                    pqcVar.K0 = System.currentTimeMillis();
                    pqcVar.r(false);
                    pqcVar.q0 = pqcVar.p0;
                    pqcVar.y();
                    return;
                }
                return;
            case 13:
                if (pqcVar.p0 == 3) {
                    pqcVar.E.b(true, false);
                    ysc yscVar = pqcVar.w;
                    if (!yscVar.S) {
                        yscVar.S = true;
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!pqcVar.G0 && !pqcVar.E0) {
                    pqcVar.g();
                    return;
                }
                return;
        }
    }
}
