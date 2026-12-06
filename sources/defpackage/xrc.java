package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.view.animation.LinearInterpolator;
public final class xrc implements Runnable {
    public final byte a;
    public final msc b;

    public xrc(msc mscVar, byte b) {
        this.a = b;
        this.b = mscVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = true;
        msc mscVar = this.b;
        switch (b) {
            case 0:
                mscVar.u0.b();
                return;
            case 1:
                mscVar.u0.b();
                return;
            case 2:
                mscVar.u0.b();
                return;
            case 3:
                urc urcVar = mscVar.a0;
                urcVar.d0 = false;
                urcVar.invalidate();
                return;
            case 4:
                mscVar.u0.b();
                return;
            case 5:
                mscVar.q0 = mscVar.p0;
                mscVar.y();
                return;
            case 6:
                mscVar.s();
                return;
            case 7:
                int[] iArr = new int[2];
                mscVar.f0.getLocationOnScreen(iArr);
                int i = iArr[0];
                int i2 = iArr[1];
                mscVar.e.getLocationOnScreen(iArr);
                mscVar.e.setTranslationX(ul.M(42.0f) + (i - iArr[0]));
                mscVar.e.setTranslationY(ul.M(44.0f) + (i2 - iArr[1]));
                mscVar.h.getLocationOnScreen(iArr);
                mscVar.h.setTranslationX(ul.M(42.0f) + (i - iArr[0]));
                mscVar.h.setTranslationY(ul.M(44.0f) + (i2 - iArr[1]));
                mscVar.f.getLocationOnScreen(iArr);
                mscVar.f.setTranslationX(ul.M(42.0f) + (i - iArr[0]));
                mscVar.f.setTranslationY(ul.M(44.0f) + (i2 - iArr[1]));
                mscVar.n.getLocationOnScreen(iArr);
                mscVar.n.setTranslationX((((mscVar.f0.getWidth() + i) - iArr[0]) - ul.M(49.0f)) - ul.M(60.0f));
                mscVar.n.setTranslationY(ul.M(44.0f) + (i2 - iArr[1]));
                mscVar.n.setAlpha(1.0f);
                mscVar.e.setAlpha(1.0f);
                mscVar.h.setAlpha(1.0f);
                mscVar.f.setAlpha(1.0f);
                mscVar.n.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                mscVar.e.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                mscVar.h.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                mscVar.f.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                return;
            case 8:
                mscVar.u0.b();
                return;
            case 9:
                int i3 = fma.a1;
                if (i3 < 2) {
                    fma.a1 = i3 + 1;
                    SharedPreferences.Editor edit = qh7.e1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", fma.a1);
                    edit.apply();
                    mscVar.O0.setTranslationY(mscVar.O.getY() + ul.M(36.0f));
                    mscVar.O0.w();
                    return;
                }
                return;
            case 10:
                mscVar.u0.b();
                return;
            case 11:
                mscVar.u0.setAlpha(1.0f);
                mscVar.u0.invalidate();
                ValueAnimator a = mscVar.a(true);
                mscVar.I.setAlpha(0.0f);
                mscVar.J.setAlpha(0.0f);
                mscVar.O.setAlpha(0.0f);
                mscVar.Y.setAlpha(0.0f);
                mscVar.j0.setAlpha(0.0f);
                mscVar.h0.setAlpha(0.0f);
                mscVar.i0.setAlpha(0.0f);
                mscVar.L.setAlpha(0.0f);
                mscVar.M0.setAlpha(0.0f);
                mscVar.Z.c0 = true;
                ul.f3(new bnc(mscVar, a, (byte) 16), 32L);
                return;
            case 12:
                mscVar.R0 = false;
                wuc wucVar = mscVar.N0;
                if (wucVar == null || !wucVar.W) {
                    z = false;
                }
                if (mscVar.z0 && mscVar.x0 && !mscVar.C0 && !z) {
                    mscVar.K0 = System.currentTimeMillis();
                    mscVar.r(false);
                    mscVar.q0 = mscVar.p0;
                    mscVar.y();
                    return;
                }
                return;
            case 13:
                if (mscVar.p0 == 3) {
                    mscVar.E.b(true, false);
                    vuc vucVar = mscVar.w;
                    if (!vucVar.S) {
                        vucVar.S = true;
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!mscVar.G0 && !mscVar.E0) {
                    mscVar.g();
                    return;
                }
                return;
        }
    }
}
