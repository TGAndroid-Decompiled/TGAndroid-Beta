package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class whb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public whb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        View view;
        byte b = this.a;
        boolean z = true;
        int i2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((fib) obj).y.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                ((hib) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                umb umbVar = (umb) obj;
                umbVar.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                umbVar.a.invalidate();
                return;
            case 3:
                bvb bvbVar = (bvb) obj;
                bvbVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bvbVar.C.invalidate();
                return;
            case 4:
                dzb dzbVar = (dzb) obj;
                dzbVar.getClass();
                dzbVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dzbVar.z0.invalidate();
                dzbVar.E0.invalidate();
                dzbVar.T1.setAlpha(dzbVar.q1);
                dzbVar.S1.invalidate();
                dzbVar.X0();
                return;
            case 5:
                dzb dzbVar2 = ((syb) obj).a;
                dzbVar2.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dzbVar2.z0.invalidate();
                dzbVar2.E0.invalidate();
                dzbVar2.T1.setAlpha(dzbVar2.q1);
                dzbVar2.S1.invalidate();
                dzbVar2.X0();
                return;
            case 6:
                fzb fzbVar = (fzb) ((eo3) ((jb) obj).b).b;
                fzbVar.getTransitionParams().L1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fzbVar.invalidate();
                return;
            case 7:
                ozb ozbVar = (ozb) obj;
                ozbVar.N = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ozbVar.invalidate();
                return;
            case 8:
                p5c p5cVar = (p5c) obj;
                p5cVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int childCount = p5cVar.a.getChildCount();
                while (i2 < childCount) {
                    int S = RecyclerView.S(p5cVar.a.getChildAt(i2));
                    int i3 = p5cVar.d.e;
                    if (S >= i3 && i3 > 0) {
                        p5cVar.a.getChildAt(i2).setAlpha(p5cVar.F);
                    } else {
                        p5cVar.a.getChildAt(i2).setAlpha(1.0f);
                    }
                    i2++;
                }
                return;
            case 9:
                j6c j6cVar = (j6c) obj;
                j6cVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j6cVar.invalidate();
                return;
            case 10:
                f8c f8cVar = (f8c) obj;
                f8cVar.getClass();
                f8cVar.W0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 11:
                c8c c8cVar = (c8c) obj;
                c8cVar.j5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c8cVar.m0();
                return;
            case 12:
                ((d8c) obj).setViewsOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 13:
                x9c x9cVar = (x9c) obj;
                x9cVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x9cVar.m();
                return;
            case 14:
                ((xac) obj).g(valueAnimator);
                return;
            case 15:
                aec aecVar = (aec) obj;
                aecVar.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aecVar.invalidate();
                return;
            case 16:
                oic oicVar = (oic) obj;
                oicVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oicVar.c0 = valueAnimator.getAnimatedFraction();
                oicVar.invalidate();
                return;
            case 17:
                lkc lkcVar = (lkc) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lkcVar.b = floatValue;
                lkcVar.setTranslationY(floatValue);
                return;
            case 18:
                lrc lrcVar = (lrc) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lrcVar.setAnimationIdicatorProgress(floatValue2);
                krc krcVar = lrcVar.E;
                if (krcVar != null) {
                    krcVar.a(floatValue2);
                    return;
                }
                return;
            case 19:
                msc mscVar = (msc) obj;
                mscVar.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mscVar.invalidate();
                return;
            case 20:
                etc etcVar = (etc) obj;
                etcVar.y0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                etcVar.x();
                return;
            case 21:
                vtc vtcVar = (vtc) obj;
                vtcVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vtcVar.b.invalidate();
                return;
            case 22:
                ezc ezcVar = (ezc) obj;
                ezcVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ezcVar.invalidate();
                return;
            case 23:
                mzc mzcVar = (mzc) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mzcVar.c.setRotationY(floatValue3);
                if (floatValue3 <= 90.0f) {
                    z = false;
                }
                FrameLayout frameLayout = mzcVar.d;
                if (z) {
                    i = 4;
                } else {
                    i = 0;
                }
                frameLayout.setVisibility(i);
                FrameLayout frameLayout2 = mzcVar.e;
                if (!z) {
                    i2 = 4;
                }
                frameLayout2.setVisibility(i2);
                return;
            case 24:
                j0d j0dVar = (j0d) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h0d h0dVar = j0dVar.q;
                v0d v0dVar = j0dVar.i;
                RectF rectF = j0dVar.n;
                RectF rectF2 = j0dVar.o;
                if (!j0dVar.v) {
                    j0dVar.e();
                    float interpolation = j0dVar.k.getInterpolation(Math.min(1.0f, floatValue4 * 2.0f));
                    f32 f32Var = j0dVar.c;
                    if (f32Var != null) {
                        f32Var.V0(interpolation);
                    } else {
                        j0dVar.b.setTranslationY(view.getHeight() * interpolation);
                    }
                    if (j0dVar.p != null && !rectF2.isEmpty()) {
                        pm1 M6 = j0dVar.e.M6(j0dVar.f);
                        pm1 pm1Var = j0dVar.p;
                        if (M6 != pm1Var) {
                            pm1Var.I0.i(false);
                            j0dVar.p = M6;
                        } else {
                            M6 = pm1Var;
                        }
                        if (M6 != null && !j0dVar.s) {
                            M6.I0.i(true);
                            sxc sxcVar = j0dVar.p.I0.m;
                            if (sxcVar != null && sxcVar.isAttachedToWindow()) {
                                rectF2.set(j0dVar.c(sxcVar));
                                j0dVar.r = floatValue4;
                                float h = lu2.h(floatValue4, 0.25f, 0.5f, 1.0f, 0.0f);
                                float B = kwb.B(h, 2.0f, 3.0f, h * h);
                                v0dVar.setAlpha((1.0f - B) * j0dVar.l);
                                h0dVar.setAlpha(B);
                                j0dVar.d();
                                float f = 1.0f - floatValue4;
                                float centerX = ((rectF2.centerX() - rectF.centerX()) * 0.35f) + rectF.centerX();
                                float min = Math.min(rectF.centerY(), rectF2.centerY()) - bm.M(150.0f);
                                float f2 = f * f;
                                float f3 = f * 2.0f * floatValue4;
                                float f4 = floatValue4 * floatValue4;
                                float centerX2 = (rectF2.centerX() * f4) + (centerX * f3) + (rectF.centerX() * f2);
                                float centerY = (rectF2.centerY() * f4) + (f3 * min) + (rectF.centerY() * f2);
                                j0dVar.b(centerX2, centerY, ((rectF2.width() - rectF.width()) * floatValue4) + rectF.width());
                                if (floatValue4 < 0.92f) {
                                    j0dVar.j.g(centerX2, centerY);
                                }
                                j0dVar.h.invalidate();
                                return;
                            }
                            rectF2.setEmpty();
                            v0dVar.setAlpha(0.0f);
                            h0dVar.setAlpha(0.0f);
                            return;
                        }
                        rectF2.setEmpty();
                        v0dVar.setAlpha(0.0f);
                        h0dVar.setAlpha(0.0f);
                        return;
                    }
                    return;
                }
                return;
            case 25:
                v0d v0dVar2 = (v0d) obj;
                v0dVar2.j0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v0dVar2.b();
                return;
            case 26:
                ((h1d) obj).n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 27:
                g2d g2dVar = (g2d) obj;
                g2dVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g2dVar.invalidate();
                return;
            case 28:
                i2d i2dVar = (i2d) obj;
                Float f5 = (Float) valueAnimator.getAnimatedValue();
                i2dVar.w = f5.floatValue();
                i2dVar.f.a(f5);
                View view2 = i2dVar.a;
                view2.setAlpha(1.0f - i2d.c(0.05f, 0.45f, i2dVar.w));
                view2.setScaleX(1.0f - (i2dVar.w * 0.06f));
                EditTextBoldCursor editTextBoldCursor = i2dVar.b;
                editTextBoldCursor.setAlpha(i2d.c(0.3f, 0.9f, i2dVar.w));
                editTextBoldCursor.setTranslationX((1.0f - i2dVar.w) * k10.d(80.0f, i2dVar.getWidth(), 0));
                i2dVar.invalidate();
                return;
            default:
                ((a3d) obj).y0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
