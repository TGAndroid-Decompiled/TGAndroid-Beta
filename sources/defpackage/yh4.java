package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class yh4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public yh4(dy5 dy5Var, RectF rectF) {
        this.a = (byte) 18;
        this.b = dy5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        float f2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bi4 bi4Var = (bi4) obj;
                bi4Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bi4Var.invalidate();
                return;
            case 1:
                ((aj4) obj).f(valueAnimator);
                return;
            case 2:
                aj4 aj4Var = ((si4) obj).F;
                aj4Var.G.invalidate();
                aj4Var.invalidate();
                return;
            case 3:
                zj4 zj4Var = (zj4) obj;
                zj4Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ImageView imageView = zj4Var.c;
                imageView.setAlpha(floatValue);
                float f3 = (floatValue * 0.5f) + 0.5f;
                imageView.setScaleX(f3);
                imageView.setScaleY(f3);
                View view = zj4Var.f;
                float f4 = 1.0f - floatValue;
                view.setAlpha(f4);
                float f5 = (f4 * 0.5f) + 0.5f;
                view.setScaleX(f5);
                view.setScaleY(f5);
                return;
            case 4:
                kn4 kn4Var = (kn4) obj;
                kn4Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kn4Var.i();
                return;
            case 5:
                ln4 ln4Var = (ln4) obj;
                ln4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ln4Var.invalidate();
                return;
            case 6:
                ((ro4) obj).o.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 7:
                ((cx4) obj).h1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 8:
                fd5 fd5Var = (fd5) obj;
                fd5Var.K2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fd5Var.E1(true);
                fd5Var.k1.invalidate();
                fd5Var.F1.invalidate();
                return;
            case 9:
                rc5 rc5Var = (rc5) obj;
                rc5Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rc5Var.a.invalidate();
                return;
            case 10:
                vc5 vc5Var = (vc5) obj;
                vc5Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fd5 fd5Var2 = vc5Var.L;
                fd5Var2.F1.invalidate();
                fd5Var2.P3.invalidate();
                fd5Var2.b.invalidate();
                fd5Var2.A1();
                return;
            case 11:
                ne5 ne5Var = (ne5) obj;
                le5 le5Var = ne5Var.a;
                if (!ne5Var.H) {
                    float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    ne5Var.d0 = floatValue2;
                    ne5Var.W.setPinnedProgress(floatValue2);
                    le5Var.setScaleX(1.0f - (ne5Var.d0 * 0.6f));
                    le5Var.setScaleY(1.0f - (ne5Var.d0 * 0.6f));
                    if (ne5Var.Y) {
                        ne5Var.j();
                        return;
                    }
                    return;
                }
                return;
            case 12:
                ve5 ve5Var = (ve5) obj;
                ve5Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ve5Var.d();
                return;
            case 13:
                wg5 wg5Var = (wg5) obj;
                bf0 bf0Var = wg5Var.a;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (wg5Var.I) {
                    f = 1.0f - (0.18f * floatValue3);
                } else {
                    f = 0.82f + (0.18f * floatValue3);
                }
                bf0Var.setScaleX(f);
                bf0Var.setScaleY(f);
                if (!wg5Var.I) {
                    floatValue3 = 1.0f - floatValue3;
                }
                wg5Var.J = floatValue3;
                wg5Var.invalidate();
                return;
            case 14:
                gk5 gk5Var = (gk5) obj;
                gk5Var.A0 = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                gk5Var.invalidate();
                return;
            case 15:
                vr5 vr5Var = (vr5) obj;
                vr5Var.getClass();
                vr5Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 16:
                ix5 ix5Var = (ix5) obj;
                ix5Var.X1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ix5Var.b.invalidate();
                return;
            case 17:
                ix5 ix5Var2 = ((hx5) obj).e;
                ix5Var2.a2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ix5Var2.b.invalidate();
                return;
            case 18:
                dy5 dy5Var = (dy5) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zx5 zx5Var = dy5Var.C;
                if (zx5Var != null) {
                    zx5Var.setProgress(floatValue4);
                }
                dy5Var.y(floatValue4);
                return;
            case 19:
                ((zx5) obj).setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 20:
                l06 l06Var = (l06) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l06Var.s = floatValue5;
                l06Var.d(floatValue5);
                return;
            case 21:
                LimitPreviewView limitPreviewView = (LimitPreviewView) obj;
                int i = LimitPreviewView.p0;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue6 < 0.5f) {
                    f2 = (floatValue6 / 0.5f) * (-7.0f);
                } else {
                    f2 = (1.0f - ((floatValue6 - 0.5f) / 0.5f)) * (-7.0f);
                }
                limitPreviewView.c0 = f2;
                return;
            case 22:
                vc6 vc6Var = (vc6) obj;
                vc6Var.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vc6Var.invalidateSelf();
                return;
            case 23:
                ba8 ba8Var = (ba8) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ba8Var.c.setAlpha(floatValue7);
                ba8Var.a.setAlpha(pl.T1(0.0f, 0.5f, floatValue7));
                ba8Var.invalidate();
                return;
            case 24:
                ((qd6) obj).invalidate();
                return;
            case 25:
                jd6 jd6Var = (jd6) obj;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Drawable drawable = jd6Var.e;
                if (drawable != null) {
                    drawable.setAlpha((int) (pl.T1(jd6Var.f, 1.0f, floatValue8) * 255.0f));
                    jd6Var.h.invalidate();
                    return;
                }
                return;
            case 26:
                float floatValue9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jd6 jd6Var2 = (jd6) ((be5) obj).b;
                Drawable drawable2 = jd6Var2.e;
                if (drawable2 != null) {
                    drawable2.setAlpha((int) (pl.T1(1.0f, jd6Var2.f, floatValue9) * 255.0f));
                    jd6Var2.h.invalidate();
                    return;
                }
                return;
            case 27:
                ((wg6) obj).v0();
                return;
            case 28:
                ((jh8) obj).L.f0.invalidate();
                return;
            default:
                ((on7) obj).invalidate();
                return;
        }
    }

    public yh4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
