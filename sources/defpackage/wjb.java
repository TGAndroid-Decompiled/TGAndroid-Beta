package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class wjb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public wjb(Object obj, byte b) {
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
                ((yjb) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                lob lobVar = (lob) obj;
                lobVar.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lobVar.a.invalidate();
                return;
            case 2:
                twb twbVar = (twb) obj;
                twbVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                twbVar.C.invalidate();
                return;
            case 3:
                vyb vybVar = (vyb) obj;
                vybVar.getClass();
                vybVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vybVar.getTextView().setAlpha(vybVar.F);
                vybVar.requestLayout();
                vybVar.invalidate();
                return;
            case 4:
                y0c y0cVar = (y0c) obj;
                y0cVar.getClass();
                y0cVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y0cVar.z0.invalidate();
                y0cVar.E0.invalidate();
                y0cVar.T1.setAlpha(y0cVar.q1);
                y0cVar.S1.invalidate();
                y0cVar.Y0();
                return;
            case 5:
                y0c y0cVar2 = ((n0c) obj).a;
                y0cVar2.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y0cVar2.z0.invalidate();
                y0cVar2.E0.invalidate();
                y0cVar2.T1.setAlpha(y0cVar2.q1);
                y0cVar2.S1.invalidate();
                y0cVar2.Y0();
                return;
            case 6:
                a1c a1cVar = (a1c) ((qo3) ((jb) obj).b).b;
                a1cVar.getTransitionParams().L1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a1cVar.invalidate();
                return;
            case 7:
                j1c j1cVar = (j1c) obj;
                j1cVar.N = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j1cVar.invalidate();
                return;
            case 8:
                l7c l7cVar = (l7c) obj;
                l7cVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int childCount = l7cVar.a.getChildCount();
                while (i2 < childCount) {
                    int T = RecyclerView.T(l7cVar.a.getChildAt(i2));
                    int i3 = l7cVar.d.e;
                    if (T >= i3 && i3 > 0) {
                        l7cVar.a.getChildAt(i2).setAlpha(l7cVar.F);
                    } else {
                        l7cVar.a.getChildAt(i2).setAlpha(1.0f);
                    }
                    i2++;
                }
                return;
            case 9:
                f8c f8cVar = (f8c) obj;
                f8cVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f8cVar.invalidate();
                return;
            case 10:
                bac bacVar = (bac) obj;
                bacVar.getClass();
                bacVar.X0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 11:
                y9c y9cVar = (y9c) obj;
                y9cVar.j5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y9cVar.n0();
                return;
            case 12:
                ((z9c) obj).setViewsOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 13:
                tbc tbcVar = (tbc) obj;
                tbcVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tbcVar.m();
                return;
            case 14:
                ((tcc) obj).g(valueAnimator);
                return;
            case 15:
                xfc xfcVar = (xfc) obj;
                xfcVar.c0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xfcVar.invalidate();
                return;
            case 16:
                ((vhc) obj).w0(valueAnimator);
                return;
            case 17:
                gkc gkcVar = (gkc) obj;
                gkcVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gkcVar.c0 = valueAnimator.getAnimatedFraction();
                gkcVar.invalidate();
                return;
            case 18:
                dmc dmcVar = (dmc) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dmcVar.b = floatValue;
                dmcVar.setTranslationY(floatValue);
                return;
            case 19:
                etc etcVar = (etc) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                etcVar.setAnimationIdicatorProgress(floatValue2);
                dtc dtcVar = etcVar.E;
                if (dtcVar != null) {
                    dtcVar.a(floatValue2);
                    return;
                }
                return;
            case 20:
                guc gucVar = (guc) obj;
                gucVar.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gucVar.invalidate();
                return;
            case 21:
                yuc yucVar = (yuc) obj;
                yucVar.y0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yucVar.x();
                return;
            case 22:
                pvc pvcVar = (pvc) obj;
                pvcVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pvcVar.b.invalidate();
                return;
            case 23:
                a1d a1dVar = (a1d) obj;
                a1dVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a1dVar.invalidate();
                return;
            case 24:
                i1d i1dVar = (i1d) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i1dVar.c.setRotationY(floatValue3);
                if (floatValue3 <= 90.0f) {
                    z = false;
                }
                FrameLayout frameLayout = i1dVar.d;
                if (z) {
                    i = 4;
                } else {
                    i = 0;
                }
                frameLayout.setVisibility(i);
                FrameLayout frameLayout2 = i1dVar.e;
                if (!z) {
                    i2 = 4;
                }
                frameLayout2.setVisibility(i2);
                return;
            case 25:
                e2d e2dVar = (e2d) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c2d c2dVar = e2dVar.q;
                q2d q2dVar = e2dVar.i;
                RectF rectF = e2dVar.n;
                RectF rectF2 = e2dVar.o;
                if (!e2dVar.v) {
                    e2dVar.e();
                    float interpolation = e2dVar.k.getInterpolation(Math.min(1.0f, floatValue4 * 2.0f));
                    b32 b32Var = e2dVar.c;
                    if (b32Var != null) {
                        b32Var.V0(interpolation);
                    } else {
                        e2dVar.b.setTranslationY(view.getHeight() * interpolation);
                    }
                    if (e2dVar.p != null && !rectF2.isEmpty()) {
                        li2 L6 = e2dVar.e.L6(e2dVar.f);
                        li2 li2Var = e2dVar.p;
                        if (L6 != li2Var) {
                            li2Var.E0.q(false);
                            e2dVar.p = L6;
                        } else {
                            L6 = li2Var;
                        }
                        if (L6 != null && !e2dVar.s) {
                            L6.E0.q(true);
                            nzc nzcVar = e2dVar.p.E0.m;
                            if (nzcVar != null && nzcVar.isAttachedToWindow()) {
                                rectF2.set(e2dVar.c(nzcVar));
                                e2dVar.r = floatValue4;
                                float g = zu2.g(floatValue4, 0.25f, 0.5f, 1.0f, 0.0f);
                                float z2 = l4c.z(g, 2.0f, 3.0f, g * g);
                                q2dVar.setAlpha((1.0f - z2) * e2dVar.l);
                                c2dVar.setAlpha(z2);
                                e2dVar.d();
                                float f = 1.0f - floatValue4;
                                float centerX = ((rectF2.centerX() - rectF.centerX()) * 0.35f) + rectF.centerX();
                                float min = Math.min(rectF.centerY(), rectF2.centerY()) - bm.M(150.0f);
                                float f2 = f * f;
                                float f3 = f * 2.0f * floatValue4;
                                float f4 = floatValue4 * floatValue4;
                                float centerX2 = (rectF2.centerX() * f4) + (centerX * f3) + (rectF.centerX() * f2);
                                float centerY = (rectF2.centerY() * f4) + (f3 * min) + (rectF.centerY() * f2);
                                e2dVar.b(centerX2, centerY, ((rectF2.width() - rectF.width()) * floatValue4) + rectF.width());
                                if (floatValue4 < 0.92f) {
                                    e2dVar.j.g(centerX2, centerY);
                                }
                                e2dVar.h.invalidate();
                                return;
                            }
                            rectF2.setEmpty();
                            q2dVar.setAlpha(0.0f);
                            c2dVar.setAlpha(0.0f);
                            return;
                        }
                        rectF2.setEmpty();
                        q2dVar.setAlpha(0.0f);
                        c2dVar.setAlpha(0.0f);
                        return;
                    }
                    return;
                }
                return;
            case 26:
                q2d q2dVar2 = (q2d) obj;
                q2dVar2.j0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q2dVar2.b();
                return;
            case 27:
                ((d3d) obj).n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 28:
                c4d c4dVar = (c4d) obj;
                c4dVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c4dVar.invalidate();
                return;
            default:
                e4d e4dVar = (e4d) obj;
                Float f5 = (Float) valueAnimator.getAnimatedValue();
                e4dVar.w = f5.floatValue();
                e4dVar.f.a(f5);
                View view2 = e4dVar.a;
                view2.setAlpha(1.0f - e4d.c(0.05f, 0.45f, e4dVar.w));
                view2.setScaleX(1.0f - (e4dVar.w * 0.06f));
                EditTextBoldCursor editTextBoldCursor = e4dVar.b;
                editTextBoldCursor.setAlpha(e4d.c(0.3f, 0.9f, e4dVar.w));
                editTextBoldCursor.setTranslationX((1.0f - e4dVar.w) * o40.d(80.0f, e4dVar.getWidth(), 0));
                e4dVar.invalidate();
                return;
        }
    }
}
