package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class zh4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public zh4(gv5 gv5Var, RectF rectF) {
        this.a = (byte) 16;
        this.b = gv5Var;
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
                bi4Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ImageView imageView = bi4Var.c;
                imageView.setAlpha(floatValue);
                float f3 = (floatValue * 0.5f) + 0.5f;
                imageView.setScaleX(f3);
                imageView.setScaleY(f3);
                View view = bi4Var.f;
                float f4 = 1.0f - floatValue;
                view.setAlpha(f4);
                float f5 = (f4 * 0.5f) + 0.5f;
                view.setScaleX(f5);
                view.setScaleY(f5);
                return;
            case 1:
                nl4 nl4Var = (nl4) obj;
                nl4Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nl4Var.i();
                return;
            case 2:
                ol4 ol4Var = (ol4) obj;
                ol4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ol4Var.invalidate();
                return;
            case 3:
                ((um4) obj).o.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 4:
                ((xu4) obj).l1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 5:
                ha5 ha5Var = (ha5) obj;
                ha5Var.O2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ha5Var.K1(true);
                ha5Var.o1.invalidate();
                ha5Var.J1.invalidate();
                return;
            case 6:
                u95 u95Var = (u95) obj;
                u95Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u95Var.a.invalidate();
                return;
            case 7:
                x95 x95Var = (x95) obj;
                x95Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ha5 ha5Var2 = x95Var.L;
                ha5Var2.J1.invalidate();
                ha5Var2.T3.invalidate();
                ha5Var2.b.invalidate();
                ha5Var2.G1();
                return;
            case 8:
                pb5 pb5Var = (pb5) obj;
                nb5 nb5Var = pb5Var.a;
                if (!pb5Var.H) {
                    float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    pb5Var.d0 = floatValue2;
                    pb5Var.W.setPinnedProgress(floatValue2);
                    nb5Var.setScaleX(1.0f - (pb5Var.d0 * 0.6f));
                    nb5Var.setScaleY(1.0f - (pb5Var.d0 * 0.6f));
                    if (pb5Var.Y) {
                        pb5Var.j();
                        return;
                    }
                    return;
                }
                return;
            case 9:
                xb5 xb5Var = (xb5) obj;
                xb5Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xb5Var.d();
                return;
            case 10:
                zd5 zd5Var = (zd5) obj;
                de0 de0Var = zd5Var.a;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (zd5Var.I) {
                    f = 1.0f - (0.18f * floatValue3);
                } else {
                    f = 0.82f + (0.18f * floatValue3);
                }
                de0Var.setScaleX(f);
                de0Var.setScaleY(f);
                if (!zd5Var.I) {
                    floatValue3 = 1.0f - floatValue3;
                }
                zd5Var.J = floatValue3;
                zd5Var.invalidate();
                return;
            case 11:
                jh5 jh5Var = (jh5) obj;
                jh5Var.A0 = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                jh5Var.invalidate();
                return;
            case 12:
                zo5 zo5Var = (zo5) obj;
                zo5Var.getClass();
                zo5Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 13:
                lu5 lu5Var = (lu5) obj;
                lu5Var.b2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lu5Var.b.invalidate();
                return;
            case 14:
                lu5 lu5Var2 = ((ku5) obj).e;
                lu5Var2.e2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                lu5Var2.b.invalidate();
                return;
            case 15:
                ((cv5) obj).setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 16:
                gv5 gv5Var = (gv5) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cv5 cv5Var = gv5Var.C;
                if (cv5Var != null) {
                    cv5Var.setProgress(floatValue4);
                }
                gv5Var.y(floatValue4);
                return;
            case 17:
                ox5 ox5Var = (ox5) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ox5Var.s = floatValue5;
                ox5Var.d(floatValue5);
                return;
            case 18:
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
            case 19:
                y96 y96Var = (y96) obj;
                y96Var.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y96Var.invalidateSelf();
                return;
            case 20:
                a78 a78Var = (a78) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a78Var.c.setAlpha(floatValue7);
                a78Var.a.setAlpha(gl.S1(0.0f, 0.5f, floatValue7));
                a78Var.invalidate();
                return;
            case 21:
                ((sa6) obj).invalidate();
                return;
            case 22:
                la6 la6Var = (la6) obj;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Drawable drawable = la6Var.e;
                if (drawable != null) {
                    drawable.setAlpha((int) (gl.S1(la6Var.f, 1.0f, floatValue8) * 255.0f));
                    la6Var.h.invalidate();
                    return;
                }
                return;
            case 23:
                float floatValue9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                la6 la6Var2 = (la6) ((yd5) obj).b;
                Drawable drawable2 = la6Var2.e;
                if (drawable2 != null) {
                    drawable2.setAlpha((int) (gl.S1(1.0f, la6Var2.f, floatValue9) * 255.0f));
                    la6Var2.h.invalidate();
                    return;
                }
                return;
            case 24:
                ((yd6) obj).t0();
                return;
            case 25:
                ((ge8) obj).L.f0.invalidate();
                return;
            case 26:
                ((wk7) obj).invalidate();
                return;
            case 27:
                mq7 mq7Var = (mq7) obj;
                mq7Var.f = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                mq7Var.invalidate();
                return;
            case 28:
                xw7 xw7Var = (xw7) obj;
                xw7Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xw7Var.invalidate();
                return;
            default:
                mx7 mx7Var = (mx7) obj;
                mx7Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mx7Var.invalidate();
                return;
        }
    }

    public zh4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
