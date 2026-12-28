package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.view.animation.LinearInterpolator;
public final class xgf implements Runnable {
    public final byte a;
    public final lhf b;

    public xgf(lhf lhfVar, byte b) {
        this.a = b;
        this.b = lhfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = true;
        lhf lhfVar = this.b;
        switch (b) {
            case 0:
                lhfVar.x0.b();
                return;
            case 1:
                lhfVar.x0.b();
                return;
            case 2:
                lhfVar.x0.b();
                return;
            case 3:
                ugf ugfVar = lhfVar.d0;
                ugfVar.g0 = false;
                ugfVar.invalidate();
                return;
            case 4:
                lhfVar.x0.b();
                return;
            case 5:
                lhfVar.t0 = lhfVar.s0;
                lhfVar.y();
                return;
            case 6:
                lhfVar.s();
                return;
            case 7:
                int[] iArr = new int[2];
                lhfVar.i0.getLocationOnScreen(iArr);
                int i = iArr[0];
                int i2 = iArr[1];
                lhfVar.e.getLocationOnScreen(iArr);
                lhfVar.e.setTranslationX(nm.M(42.0f) + (i - iArr[0]));
                lhfVar.e.setTranslationY(nm.M(44.0f) + (i2 - iArr[1]));
                lhfVar.h.getLocationOnScreen(iArr);
                lhfVar.h.setTranslationX(nm.M(42.0f) + (i - iArr[0]));
                lhfVar.h.setTranslationY(nm.M(44.0f) + (i2 - iArr[1]));
                lhfVar.f.getLocationOnScreen(iArr);
                lhfVar.f.setTranslationX(nm.M(42.0f) + (i - iArr[0]));
                lhfVar.f.setTranslationY(nm.M(44.0f) + (i2 - iArr[1]));
                lhfVar.n.getLocationOnScreen(iArr);
                lhfVar.n.setTranslationX((((lhfVar.i0.getWidth() + i) - iArr[0]) - nm.M(49.0f)) - nm.M(60.0f));
                lhfVar.n.setTranslationY(nm.M(44.0f) + (i2 - iArr[1]));
                lhfVar.n.setAlpha(1.0f);
                lhfVar.e.setAlpha(1.0f);
                lhfVar.h.setAlpha(1.0f);
                lhfVar.f.setAlpha(1.0f);
                lhfVar.n.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                lhfVar.e.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                lhfVar.h.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                lhfVar.f.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                return;
            case 8:
                lhfVar.x0.b();
                return;
            case 9:
                int i3 = fna.b1;
                if (i3 < 2) {
                    fna.b1 = i3 + 1;
                    SharedPreferences.Editor edit = gj7.g1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", fna.b1);
                    edit.apply();
                    lhfVar.R0.setTranslationY(lhfVar.R.getY() + nm.M(36.0f));
                    lhfVar.R0.y();
                    return;
                }
                return;
            case 10:
                lhfVar.x0.b();
                return;
            case 11:
                lhfVar.x0.setAlpha(1.0f);
                lhfVar.x0.invalidate();
                ValueAnimator a = lhfVar.a(true);
                lhfVar.L.setAlpha(0.0f);
                lhfVar.M.setAlpha(0.0f);
                lhfVar.R.setAlpha(0.0f);
                lhfVar.b0.setAlpha(0.0f);
                lhfVar.m0.setAlpha(0.0f);
                lhfVar.k0.setAlpha(0.0f);
                lhfVar.l0.setAlpha(0.0f);
                lhfVar.O.setAlpha(0.0f);
                lhfVar.P0.setAlpha(0.0f);
                lhfVar.c0.f0 = true;
                nm.i3(new g7f(lhfVar, a, (byte) 25), 32L);
                return;
            case 12:
                lhfVar.U0 = false;
                zjf zjfVar = lhfVar.Q0;
                if (zjfVar == null || !zjfVar.c0) {
                    z = false;
                }
                if (lhfVar.C0 && lhfVar.A0 && !lhfVar.F0 && !z) {
                    lhfVar.N0 = System.currentTimeMillis();
                    lhfVar.r(false);
                    lhfVar.t0 = lhfVar.s0;
                    lhfVar.y();
                    return;
                }
                return;
            case 13:
                if (lhfVar.s0 == 3) {
                    lhfVar.H.b(true, false);
                    yjf yjfVar = lhfVar.w;
                    if (!yjfVar.V) {
                        yjfVar.V = true;
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!lhfVar.J0 && !lhfVar.H0) {
                    lhfVar.g();
                    return;
                }
                return;
        }
    }
}
