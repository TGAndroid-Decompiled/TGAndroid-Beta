package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class wwb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public wwb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        View view;
        View view2;
        byte b = this.a;
        boolean z = true;
        int i2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                cyb cybVar = (cyb) obj;
                cybVar.getClass();
                cybVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cybVar.z0.invalidate();
                cybVar.E0.invalidate();
                cybVar.T1.setAlpha(cybVar.q1);
                cybVar.S1.invalidate();
                cybVar.X0();
                return;
            case 1:
                cyb cybVar2 = ((rxb) obj).a;
                cybVar2.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cybVar2.z0.invalidate();
                cybVar2.E0.invalidate();
                cybVar2.T1.setAlpha(cybVar2.q1);
                cybVar2.S1.invalidate();
                cybVar2.X0();
                return;
            case 2:
                eyb eybVar = (eyb) ((vn3) ((gb) obj).b).b;
                eybVar.getTransitionParams().L1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eybVar.invalidate();
                return;
            case 3:
                nyb nybVar = (nyb) obj;
                nybVar.N = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nybVar.invalidate();
                return;
            case 4:
                o4c o4cVar = (o4c) obj;
                o4cVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int childCount = o4cVar.a.getChildCount();
                while (i2 < childCount) {
                    int S = RecyclerView.S(o4cVar.a.getChildAt(i2));
                    int i3 = o4cVar.d.e;
                    if (S >= i3 && i3 > 0) {
                        o4cVar.a.getChildAt(i2).setAlpha(o4cVar.F);
                    } else {
                        o4cVar.a.getChildAt(i2).setAlpha(1.0f);
                    }
                    i2++;
                }
                return;
            case 5:
                i5c i5cVar = (i5c) obj;
                i5cVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i5cVar.invalidate();
                return;
            case 6:
                f7c f7cVar = (f7c) obj;
                f7cVar.getClass();
                f7cVar.W0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 7:
                c7c c7cVar = (c7c) obj;
                c7cVar.k5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c7cVar.n0();
                return;
            case 8:
                ((d7c) obj).setViewsOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 9:
                x8c x8cVar = (x8c) obj;
                x8cVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x8cVar.m();
                return;
            case 10:
                ((x9c) obj).g(valueAnimator);
                return;
            case 11:
                bdc bdcVar = (bdc) obj;
                bdcVar.v0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bdcVar.invalidate();
                return;
            case 12:
                nhc nhcVar = (nhc) obj;
                nhcVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nhcVar.c0 = valueAnimator.getAnimatedFraction();
                nhcVar.invalidate();
                return;
            case 13:
                ljc ljcVar = (ljc) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ljcVar.b = floatValue;
                ljcVar.setTranslationY(floatValue);
                return;
            case 14:
                lqc lqcVar = (lqc) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lqcVar.setAnimationIdicatorProgress(floatValue2);
                kqc kqcVar = lqcVar.E;
                if (kqcVar != null) {
                    kqcVar.a(floatValue2);
                    return;
                }
                return;
            case 15:
                mrc mrcVar = (mrc) obj;
                mrcVar.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mrcVar.invalidate();
                return;
            case 16:
                esc escVar = (esc) obj;
                escVar.y0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                escVar.x();
                return;
            case 17:
                vsc vscVar = (vsc) obj;
                vscVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vscVar.b.invalidate();
                return;
            case 18:
                fyc fycVar = (fyc) obj;
                fycVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fycVar.invalidate();
                return;
            case 19:
                nyc nycVar = (nyc) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nycVar.c.setRotationY(floatValue3);
                if (floatValue3 <= 90.0f) {
                    z = false;
                }
                FrameLayout frameLayout = nycVar.d;
                if (z) {
                    i = 4;
                } else {
                    i = 0;
                }
                frameLayout.setVisibility(i);
                FrameLayout frameLayout2 = nycVar.e;
                if (!z) {
                    i2 = 4;
                }
                frameLayout2.setVisibility(i2);
                return;
            case 20:
                kzc kzcVar = (kzc) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                izc izcVar = kzcVar.q;
                vzc vzcVar = kzcVar.i;
                RectF rectF = kzcVar.n;
                RectF rectF2 = kzcVar.o;
                if (!kzcVar.v) {
                    kzcVar.e();
                    float interpolation = kzcVar.k.getInterpolation(Math.min(1.0f, floatValue4 * 2.0f));
                    w22 w22Var = kzcVar.c;
                    if (w22Var != null) {
                        w22Var.V0(interpolation);
                    } else {
                        kzcVar.b.setTranslationY(view.getHeight() * interpolation);
                    }
                    if (kzcVar.p != null && !rectF2.isEmpty()) {
                        em1 M6 = kzcVar.e.M6(kzcVar.f);
                        em1 em1Var = kzcVar.p;
                        if (M6 != em1Var) {
                            em1Var.J0.i(false);
                            kzcVar.p = M6;
                        } else {
                            M6 = em1Var;
                        }
                        if (M6 != null && !kzcVar.s) {
                            M6.J0.i(true);
                            swc swcVar = kzcVar.p.J0.m;
                            if (swcVar != null && swcVar.isAttachedToWindow()) {
                                rectF2.set(kzcVar.c(swcVar));
                                kzcVar.r = floatValue4;
                                float i4 = zt2.i(floatValue4, 0.25f, 0.5f, 1.0f, 0.0f);
                                float B = wub.B(i4, 2.0f, 3.0f, i4 * i4);
                                vzcVar.setAlpha((1.0f - B) * kzcVar.l);
                                izcVar.setAlpha(B);
                                kzcVar.d();
                                float f = 1.0f - floatValue4;
                                float centerX = ((rectF2.centerX() - rectF.centerX()) * 0.35f) + rectF.centerX();
                                float min = Math.min(rectF.centerY(), rectF2.centerY()) - pl.M(150.0f);
                                float f2 = f * f;
                                float f3 = f * 2.0f * floatValue4;
                                float f4 = floatValue4 * floatValue4;
                                float centerX2 = (rectF2.centerX() * f4) + (centerX * f3) + (rectF.centerX() * f2);
                                float centerY = (rectF2.centerY() * f4) + (f3 * min) + (rectF.centerY() * f2);
                                kzcVar.b(centerX2, centerY, ((rectF2.width() - rectF.width()) * floatValue4) + rectF.width());
                                if (floatValue4 < 0.92f) {
                                    kzcVar.j.g(centerX2, centerY);
                                }
                                kzcVar.h.invalidate();
                                return;
                            }
                            rectF2.setEmpty();
                            vzcVar.setAlpha(0.0f);
                            izcVar.setAlpha(0.0f);
                            return;
                        }
                        rectF2.setEmpty();
                        vzcVar.setAlpha(0.0f);
                        izcVar.setAlpha(0.0f);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                vzc vzcVar2 = (vzc) obj;
                vzcVar2.j0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vzcVar2.b();
                return;
            case 22:
                ((h0d) obj).n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 23:
                f1d f1dVar = (f1d) obj;
                f1dVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f1dVar.invalidate();
                return;
            case 24:
                h1d h1dVar = (h1d) obj;
                Float f5 = (Float) valueAnimator.getAnimatedValue();
                h1dVar.w = f5.floatValue();
                h1dVar.f.a(f5);
                View view3 = h1dVar.a;
                view3.setAlpha(1.0f - h1d.c(0.05f, 0.45f, h1dVar.w));
                view3.setScaleX(1.0f - (h1dVar.w * 0.06f));
                EditTextBoldCursor editTextBoldCursor = h1dVar.b;
                editTextBoldCursor.setAlpha(h1d.c(0.3f, 0.9f, h1dVar.w));
                editTextBoldCursor.setTranslationX((1.0f - h1dVar.w) * a10.d(80.0f, h1dVar.getWidth(), 0));
                h1dVar.invalidate();
                return;
            case 25:
                ((x1d) obj).y0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 26:
                w1d w1dVar = (w1d) obj;
                w1dVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w1dVar.c();
                return;
            case 27:
                j2d j2dVar = (j2d) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                RectF rectF3 = j2dVar.n;
                RectF rectF4 = j2dVar.o;
                if (!j2dVar.s) {
                    j2dVar.e();
                    float interpolation2 = j2dVar.k.getInterpolation(Math.min(1.0f, floatValue5 * 2.0f));
                    w22 w22Var2 = j2dVar.a;
                    if (w22Var2 != null) {
                        w22Var2.V0(interpolation2);
                    } else {
                        j2dVar.c.setTranslationY(view2.getHeight() * interpolation2);
                    }
                    if (j2dVar.p != null && !rectF4.isEmpty()) {
                        vzc pendingDiamond = j2dVar.p.getPendingDiamond();
                        if (pendingDiamond != null) {
                            x9c x9cVar = j2dVar.p;
                            TL_wallet.walletTransaction wallettransaction = j2dVar.f;
                            TL_wallet.walletTransaction wallettransaction2 = x9cVar.W;
                            if (wallettransaction2 != null && v9c.j(wallettransaction2, wallettransaction) && pendingDiamond.isAttachedToWindow()) {
                                rectF4.set(j2dVar.d(pendingDiamond));
                            }
                        }
                        float f6 = 1.0f - floatValue5;
                        float centerX3 = ((rectF4.centerX() - rectF3.centerX()) * 0.35f) + rectF3.centerX();
                        float min2 = Math.min(rectF3.centerY(), rectF4.centerY()) - pl.M(150.0f);
                        float f7 = f6 * f6;
                        float f8 = f6 * 2.0f * floatValue5;
                        float f9 = floatValue5 * floatValue5;
                        float centerX4 = (rectF4.centerX() * f9) + (centerX3 * f8) + (rectF3.centerX() * f7);
                        float centerY2 = (rectF4.centerY() * f9) + (f8 * min2) + (rectF3.centerY() * f7);
                        j2dVar.c(centerX4, centerY2, ((rectF4.width() - rectF3.width()) * floatValue5) + rectF3.width());
                        if (floatValue5 < 0.92f) {
                            j2dVar.j.g(centerX4, centerY2);
                        }
                        j2dVar.h.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 28:
                k5d k5dVar = (k5d) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k5dVar.V = floatValue6;
                k5dVar.W.setAlpha(floatValue6);
                k5dVar.invalidate();
                return;
            default:
                ju juVar = (ju) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                juVar.b0 = floatValue7;
                juVar.j(floatValue7);
                juVar.c0.setAlpha(juVar.b0);
                juVar.S.setTranslationX(pl.M(56.0f) * juVar.b0);
                juVar.P.setTranslationX(pl.M(112.0f) * juVar.b0);
                juVar.invalidate();
                return;
        }
    }
}
