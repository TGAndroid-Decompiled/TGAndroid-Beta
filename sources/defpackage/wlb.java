package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class wlb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public wlb(Object obj, byte b) {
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
                ((ylb) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                uqb uqbVar = (uqb) obj;
                uqbVar.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uqbVar.a.invalidate();
                return;
            case 2:
                czb czbVar = (czb) obj;
                czbVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                czbVar.C.invalidate();
                return;
            case 3:
                g1c g1cVar = (g1c) obj;
                g1cVar.getClass();
                g1cVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g1cVar.getTextView().setAlpha(g1cVar.F);
                g1cVar.requestLayout();
                g1cVar.invalidate();
                return;
            case 4:
                k3c k3cVar = (k3c) obj;
                k3cVar.getClass();
                k3cVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k3cVar.z0.invalidate();
                k3cVar.E0.invalidate();
                k3cVar.T1.setAlpha(k3cVar.q1);
                k3cVar.S1.invalidate();
                k3cVar.Y0();
                return;
            case 5:
                k3c k3cVar2 = ((z2c) obj).a;
                k3cVar2.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k3cVar2.z0.invalidate();
                k3cVar2.E0.invalidate();
                k3cVar2.T1.setAlpha(k3cVar2.q1);
                k3cVar2.S1.invalidate();
                k3cVar2.Y0();
                return;
            case 6:
                m3c m3cVar = (m3c) ((ro3) ((jb) obj).b).b;
                m3cVar.getTransitionParams().L1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m3cVar.invalidate();
                return;
            case 7:
                v3c v3cVar = (v3c) obj;
                v3cVar.N = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v3cVar.invalidate();
                return;
            case 8:
                cac cacVar = (cac) obj;
                cacVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int childCount = cacVar.a.getChildCount();
                while (i2 < childCount) {
                    int U = RecyclerView.U(cacVar.a.getChildAt(i2));
                    int i3 = cacVar.d.e;
                    if (U >= i3 && i3 > 0) {
                        cacVar.a.getChildAt(i2).setAlpha(cacVar.F);
                    } else {
                        cacVar.a.getChildAt(i2).setAlpha(1.0f);
                    }
                    i2++;
                }
                return;
            case 9:
                wac wacVar = (wac) obj;
                wacVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wacVar.invalidate();
                return;
            case 10:
                scc sccVar = (scc) obj;
                sccVar.getClass();
                sccVar.X0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 11:
                pcc pccVar = (pcc) obj;
                pccVar.j5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pccVar.m0();
                return;
            case 12:
                ((qcc) obj).setViewsOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 13:
                kec kecVar = (kec) obj;
                kecVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kecVar.m();
                return;
            case 14:
                ((jfc) obj).g(valueAnimator);
                return;
            case 15:
                oic oicVar = (oic) obj;
                oicVar.c0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oicVar.invalidate();
                return;
            case 16:
                ((lkc) obj).w0(valueAnimator);
                return;
            case 17:
                anc ancVar = (anc) obj;
                ancVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ancVar.c0 = valueAnimator.getAnimatedFraction();
                ancVar.invalidate();
                return;
            case 18:
                gpc gpcVar = (gpc) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gpcVar.b = floatValue;
                gpcVar.setTranslationY(floatValue);
                return;
            case 19:
                nwc nwcVar = (nwc) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nwcVar.setAnimationIdicatorProgress(floatValue2);
                mwc mwcVar = nwcVar.E;
                if (mwcVar != null) {
                    mwcVar.a(floatValue2);
                    return;
                }
                return;
            case 20:
                oxc oxcVar = (oxc) obj;
                oxcVar.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oxcVar.invalidate();
                return;
            case 21:
                hyc hycVar = (hyc) obj;
                hycVar.y0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hycVar.x();
                return;
            case 22:
                yyc yycVar = (yyc) obj;
                yycVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yycVar.b.invalidate();
                return;
            case 23:
                i4d i4dVar = (i4d) obj;
                i4dVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i4dVar.invalidate();
                return;
            case 24:
                q4d q4dVar = (q4d) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q4dVar.c.setRotationY(floatValue3);
                if (floatValue3 <= 90.0f) {
                    z = false;
                }
                FrameLayout frameLayout = q4dVar.d;
                if (z) {
                    i = 4;
                } else {
                    i = 0;
                }
                frameLayout.setVisibility(i);
                FrameLayout frameLayout2 = q4dVar.e;
                if (!z) {
                    i2 = 4;
                }
                frameLayout2.setVisibility(i2);
                return;
            case 25:
                n5d n5dVar = (n5d) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l5d l5dVar = n5dVar.q;
                y5d y5dVar = n5dVar.i;
                RectF rectF = n5dVar.n;
                RectF rectF2 = n5dVar.o;
                if (!n5dVar.v) {
                    n5dVar.e();
                    float interpolation = n5dVar.k.getInterpolation(Math.min(1.0f, floatValue4 * 2.0f));
                    u22 u22Var = n5dVar.c;
                    if (u22Var != null) {
                        u22Var.V0(interpolation);
                    } else {
                        n5dVar.b.setTranslationY(view.getHeight() * interpolation);
                    }
                    if (n5dVar.p != null && !rectF2.isEmpty()) {
                        li2 L6 = n5dVar.e.L6(n5dVar.f);
                        li2 li2Var = n5dVar.p;
                        if (L6 != li2Var) {
                            li2Var.E0.q(false);
                            n5dVar.p = L6;
                        } else {
                            L6 = li2Var;
                        }
                        if (L6 != null && !n5dVar.s) {
                            L6.E0.q(true);
                            w2d w2dVar = n5dVar.p.E0.m;
                            if (w2dVar != null && w2dVar.isAttachedToWindow()) {
                                rectF2.set(n5dVar.c(w2dVar));
                                n5dVar.r = floatValue4;
                                float g = xu2.g(floatValue4, 0.25f, 0.5f, 1.0f, 0.0f);
                                float B = m0c.B(g, 2.0f, 3.0f, g * g);
                                y5dVar.setAlpha((1.0f - B) * n5dVar.l);
                                l5dVar.setAlpha(B);
                                n5dVar.d();
                                float f = 1.0f - floatValue4;
                                float centerX = ((rectF2.centerX() - rectF.centerX()) * 0.35f) + rectF.centerX();
                                float min = Math.min(rectF.centerY(), rectF2.centerY()) - bm.M(150.0f);
                                float f2 = f * f;
                                float f3 = f * 2.0f * floatValue4;
                                float f4 = floatValue4 * floatValue4;
                                float centerX2 = (rectF2.centerX() * f4) + (centerX * f3) + (rectF.centerX() * f2);
                                float centerY = (rectF2.centerY() * f4) + (f3 * min) + (rectF.centerY() * f2);
                                n5dVar.b(centerX2, centerY, ((rectF2.width() - rectF.width()) * floatValue4) + rectF.width());
                                if (floatValue4 < 0.92f) {
                                    n5dVar.j.g(centerX2, centerY);
                                }
                                n5dVar.h.invalidate();
                                return;
                            }
                            rectF2.setEmpty();
                            y5dVar.setAlpha(0.0f);
                            l5dVar.setAlpha(0.0f);
                            return;
                        }
                        rectF2.setEmpty();
                        y5dVar.setAlpha(0.0f);
                        l5dVar.setAlpha(0.0f);
                        return;
                    }
                    return;
                }
                return;
            case 26:
                y5d y5dVar2 = (y5d) obj;
                y5dVar2.j0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y5dVar2.b();
                return;
            case 27:
                ((l6d) obj).n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 28:
                k7d k7dVar = (k7d) obj;
                k7dVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k7dVar.invalidate();
                return;
            default:
                m7d m7dVar = (m7d) obj;
                Float f5 = (Float) valueAnimator.getAnimatedValue();
                m7dVar.w = f5.floatValue();
                m7dVar.f.a(f5);
                View view2 = m7dVar.a;
                view2.setAlpha(1.0f - m7d.c(0.05f, 0.45f, m7dVar.w));
                view2.setScaleX(1.0f - (m7dVar.w * 0.06f));
                EditTextBoldCursor editTextBoldCursor = m7dVar.b;
                editTextBoldCursor.setAlpha(m7d.c(0.3f, 0.9f, m7dVar.w));
                editTextBoldCursor.setTranslationX((1.0f - m7dVar.w) * o40.d(80.0f, m7dVar.getWidth(), 0));
                m7dVar.invalidate();
                return;
        }
    }
}
