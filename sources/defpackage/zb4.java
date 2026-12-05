package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class zb4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public zb4(ny5 ny5Var, RectF rectF) {
        this.a = (byte) 23;
        this.b = ny5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        float f2;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                ac4 ac4Var = (ac4) obj;
                ac4Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ac4Var.invalidate();
                return;
            case 1:
                xc4 xc4Var = (xc4) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < xc4Var.getChildCount()) {
                    xc4Var.getChildAt(i).setAlpha(floatValue);
                    i++;
                }
                return;
            case 2:
                xc4 xc4Var2 = (xc4) ((qc4) obj).d;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xc4Var2.I = floatValue2;
                float min = Math.min(1.0f, floatValue2 * 1.4f);
                while (i < xc4Var2.getChildCount()) {
                    xc4Var2.getChildAt(i).setAlpha(min);
                    xc4Var2.getChildAt(i).setTranslationY((1.0f - xc4Var2.I) * pl.M(6.0f));
                    i++;
                }
                xc4Var2.requestLayout();
                return;
            case 3:
                sc4 sc4Var = (sc4) obj;
                sc4Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sc4Var.b();
                sc4Var.invalidate();
                return;
            case 4:
                li4 li4Var = (li4) obj;
                li4Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                li4Var.invalidate();
                return;
            case 5:
                ((kj4) obj).f(valueAnimator);
                return;
            case 6:
                kj4 kj4Var = ((cj4) obj).F;
                kj4Var.G.invalidate();
                kj4Var.invalidate();
                return;
            case 7:
                jk4 jk4Var = (jk4) obj;
                jk4Var.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ImageView imageView = jk4Var.c;
                imageView.setAlpha(floatValue3);
                float f3 = (floatValue3 * 0.5f) + 0.5f;
                imageView.setScaleX(f3);
                imageView.setScaleY(f3);
                View view = jk4Var.f;
                float f4 = 1.0f - floatValue3;
                view.setAlpha(f4);
                float f5 = (f4 * 0.5f) + 0.5f;
                view.setScaleX(f5);
                view.setScaleY(f5);
                return;
            case 8:
                tn4 tn4Var = (tn4) obj;
                tn4Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tn4Var.i();
                return;
            case 9:
                un4 un4Var = (un4) obj;
                un4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                un4Var.invalidate();
                return;
            case 10:
                ((zo4) obj).o.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 11:
                ((kx4) obj).h1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 12:
                nd5 nd5Var = (nd5) obj;
                nd5Var.K2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nd5Var.E1(true);
                nd5Var.k1.invalidate();
                nd5Var.F1.invalidate();
                return;
            case 13:
                ad5 ad5Var = (ad5) obj;
                ad5Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ad5Var.a.invalidate();
                return;
            case 14:
                dd5 dd5Var = (dd5) obj;
                dd5Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nd5 nd5Var2 = dd5Var.L;
                nd5Var2.F1.invalidate();
                nd5Var2.P3.invalidate();
                nd5Var2.b.invalidate();
                nd5Var2.A1();
                return;
            case 15:
                ue5 ue5Var = (ue5) obj;
                se5 se5Var = ue5Var.a;
                if (!ue5Var.H) {
                    float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    ue5Var.d0 = floatValue4;
                    ue5Var.W.setPinnedProgress(floatValue4);
                    se5Var.setScaleX(1.0f - (ue5Var.d0 * 0.6f));
                    se5Var.setScaleY(1.0f - (ue5Var.d0 * 0.6f));
                    if (ue5Var.Y) {
                        ue5Var.j();
                        return;
                    }
                    return;
                }
                return;
            case 16:
                cf5 cf5Var = (cf5) obj;
                cf5Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cf5Var.d();
                return;
            case 17:
                dh5 dh5Var = (dh5) obj;
                bf0 bf0Var = dh5Var.a;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (dh5Var.I) {
                    f = 1.0f - (0.18f * floatValue5);
                } else {
                    f = 0.82f + (0.18f * floatValue5);
                }
                bf0Var.setScaleX(f);
                bf0Var.setScaleY(f);
                if (!dh5Var.I) {
                    floatValue5 = 1.0f - floatValue5;
                }
                dh5Var.J = floatValue5;
                dh5Var.invalidate();
                return;
            case 18:
                ok5 ok5Var = (ok5) obj;
                ok5Var.A0 = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                ok5Var.invalidate();
                return;
            case 19:
                cs5 cs5Var = (cs5) obj;
                cs5Var.getClass();
                cs5Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 20:
                qx5 qx5Var = (qx5) obj;
                qx5Var.X1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qx5Var.b.invalidate();
                return;
            case 21:
                qx5 qx5Var2 = ((px5) obj).e;
                qx5Var2.a2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                qx5Var2.b.invalidate();
                return;
            case 22:
                ((jy5) obj).setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 23:
                ny5 ny5Var = (ny5) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jy5 jy5Var = ny5Var.D;
                if (jy5Var != null) {
                    jy5Var.setProgress(floatValue6);
                }
                ny5Var.y(floatValue6);
                return;
            case 24:
                u06 u06Var = (u06) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u06Var.s = floatValue7;
                u06Var.d(floatValue7);
                return;
            case 25:
                LimitPreviewView limitPreviewView = (LimitPreviewView) obj;
                int i2 = LimitPreviewView.p0;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue8 < 0.5f) {
                    f2 = (floatValue8 / 0.5f) * (-7.0f);
                } else {
                    f2 = (1.0f - ((floatValue8 - 0.5f) / 0.5f)) * (-7.0f);
                }
                limitPreviewView.c0 = f2;
                return;
            case 26:
                ed6 ed6Var = (ed6) obj;
                ed6Var.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ed6Var.invalidateSelf();
                return;
            case 27:
                kb8 kb8Var = (kb8) obj;
                float floatValue9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kb8Var.c.setAlpha(floatValue9);
                kb8Var.a.setAlpha(pl.T1(0.0f, 0.5f, floatValue9));
                kb8Var.invalidate();
                return;
            case 28:
                ((ae6) obj).invalidate();
                return;
            default:
                td6 td6Var = (td6) obj;
                float floatValue10 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Drawable drawable = td6Var.e;
                if (drawable != null) {
                    drawable.setAlpha((int) (pl.T1(td6Var.f, 1.0f, floatValue10) * 255.0f));
                    td6Var.h.invalidate();
                    return;
                }
                return;
        }
    }

    public zb4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
