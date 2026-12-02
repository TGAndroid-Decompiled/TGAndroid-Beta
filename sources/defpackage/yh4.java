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

    public yh4(cy5 cy5Var, RectF rectF) {
        this.a = (byte) 18;
        this.b = cy5Var;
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
                jn4 jn4Var = (jn4) obj;
                jn4Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jn4Var.i();
                return;
            case 5:
                kn4 kn4Var = (kn4) obj;
                kn4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kn4Var.invalidate();
                return;
            case 6:
                ((qo4) obj).o.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 7:
                ((bx4) obj).h1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 8:
                ed5 ed5Var = (ed5) obj;
                ed5Var.K2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ed5Var.E1(true);
                ed5Var.k1.invalidate();
                ed5Var.F1.invalidate();
                return;
            case 9:
                qc5 qc5Var = (qc5) obj;
                qc5Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qc5Var.a.invalidate();
                return;
            case 10:
                uc5 uc5Var = (uc5) obj;
                uc5Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ed5 ed5Var2 = uc5Var.L;
                ed5Var2.F1.invalidate();
                ed5Var2.P3.invalidate();
                ed5Var2.b.invalidate();
                ed5Var2.A1();
                return;
            case 11:
                me5 me5Var = (me5) obj;
                ke5 ke5Var = me5Var.a;
                if (!me5Var.H) {
                    float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    me5Var.d0 = floatValue2;
                    me5Var.W.setPinnedProgress(floatValue2);
                    ke5Var.setScaleX(1.0f - (me5Var.d0 * 0.6f));
                    ke5Var.setScaleY(1.0f - (me5Var.d0 * 0.6f));
                    if (me5Var.Y) {
                        me5Var.j();
                        return;
                    }
                    return;
                }
                return;
            case 12:
                ue5 ue5Var = (ue5) obj;
                ue5Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ue5Var.d();
                return;
            case 13:
                vg5 vg5Var = (vg5) obj;
                af0 af0Var = vg5Var.a;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (vg5Var.I) {
                    f = 1.0f - (0.18f * floatValue3);
                } else {
                    f = 0.82f + (0.18f * floatValue3);
                }
                af0Var.setScaleX(f);
                af0Var.setScaleY(f);
                if (!vg5Var.I) {
                    floatValue3 = 1.0f - floatValue3;
                }
                vg5Var.J = floatValue3;
                vg5Var.invalidate();
                return;
            case 14:
                fk5 fk5Var = (fk5) obj;
                fk5Var.A0 = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                fk5Var.invalidate();
                return;
            case 15:
                ur5 ur5Var = (ur5) obj;
                ur5Var.getClass();
                ur5Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 16:
                hx5 hx5Var = (hx5) obj;
                hx5Var.X1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hx5Var.b.invalidate();
                return;
            case 17:
                hx5 hx5Var2 = ((gx5) obj).e;
                hx5Var2.a2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                hx5Var2.b.invalidate();
                return;
            case 18:
                cy5 cy5Var = (cy5) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yx5 yx5Var = cy5Var.C;
                if (yx5Var != null) {
                    yx5Var.setProgress(floatValue4);
                }
                cy5Var.y(floatValue4);
                return;
            case 19:
                ((yx5) obj).setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 20:
                k06 k06Var = (k06) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k06Var.s = floatValue5;
                k06Var.d(floatValue5);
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
                uc6 uc6Var = (uc6) obj;
                uc6Var.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uc6Var.invalidateSelf();
                return;
            case 23:
                ba8 ba8Var = (ba8) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ba8Var.c.setAlpha(floatValue7);
                ba8Var.a.setAlpha(ol.S1(0.0f, 0.5f, floatValue7));
                ba8Var.invalidate();
                return;
            case 24:
                ((pd6) obj).invalidate();
                return;
            case 25:
                id6 id6Var = (id6) obj;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Drawable drawable = id6Var.e;
                if (drawable != null) {
                    drawable.setAlpha((int) (ol.S1(id6Var.f, 1.0f, floatValue8) * 255.0f));
                    id6Var.h.invalidate();
                    return;
                }
                return;
            case 26:
                float floatValue9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                id6 id6Var2 = (id6) ((ae5) obj).b;
                Drawable drawable2 = id6Var2.e;
                if (drawable2 != null) {
                    drawable2.setAlpha((int) (ol.S1(1.0f, id6Var2.f, floatValue9) * 255.0f));
                    id6Var2.h.invalidate();
                    return;
                }
                return;
            case 27:
                ((vg6) obj).v0();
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
