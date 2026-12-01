package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class y1c implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public y1c(Object obj, byte b) {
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
                f2c f2cVar = (f2c) obj;
                f2cVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int childCount = f2cVar.a.getChildCount();
                while (i2 < childCount) {
                    int S = RecyclerView.S(f2cVar.a.getChildAt(i2));
                    int i3 = f2cVar.d.e;
                    if (S >= i3 && i3 > 0) {
                        f2cVar.a.getChildAt(i2).setAlpha(f2cVar.F);
                    } else {
                        f2cVar.a.getChildAt(i2).setAlpha(1.0f);
                    }
                    i2++;
                }
                return;
            case 1:
                z2c z2cVar = (z2c) obj;
                z2cVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z2cVar.invalidate();
                return;
            case 2:
                w4c w4cVar = (w4c) obj;
                w4cVar.getClass();
                w4cVar.V0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 3:
                t4c t4cVar = (t4c) obj;
                t4cVar.k5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t4cVar.n0();
                return;
            case 4:
                ((u4c) obj).setViewsOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 5:
                o6c o6cVar = (o6c) obj;
                o6cVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o6cVar.m();
                return;
            case 6:
                ((o7c) obj).g(valueAnimator);
                return;
            case 7:
                qac qacVar = (qac) obj;
                qacVar.r0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qacVar.invalidate();
                return;
            case 8:
                bfc bfcVar = (bfc) obj;
                bfcVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bfcVar.invalidate();
                return;
            case 9:
                ygc ygcVar = (ygc) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ygcVar.b = floatValue;
                ygcVar.setTranslationY(floatValue);
                return;
            case 10:
                wnc wncVar = (wnc) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wncVar.setAnimationIdicatorProgress(floatValue2);
                vnc vncVar = wncVar.E;
                if (vncVar != null) {
                    vncVar.a(floatValue2);
                    return;
                }
                return;
            case 11:
                zoc zocVar = (zoc) obj;
                zocVar.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zocVar.invalidate();
                return;
            case 12:
                spc spcVar = (spc) obj;
                spcVar.y0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                spcVar.x();
                return;
            case 13:
                jqc jqcVar = (jqc) obj;
                jqcVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jqcVar.b.invalidate();
                return;
            case 14:
                svc svcVar = (svc) obj;
                svcVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                svcVar.invalidate();
                return;
            case 15:
                awc awcVar = (awc) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                awcVar.c.setRotationY(floatValue3);
                if (floatValue3 <= 90.0f) {
                    z = false;
                }
                FrameLayout frameLayout = awcVar.d;
                if (z) {
                    i = 4;
                } else {
                    i = 0;
                }
                frameLayout.setVisibility(i);
                FrameLayout frameLayout2 = awcVar.e;
                if (!z) {
                    i2 = 4;
                }
                frameLayout2.setVisibility(i2);
                return;
            case 16:
                wwc wwcVar = (wwc) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uwc uwcVar = wwcVar.q;
                ixc ixcVar = wwcVar.i;
                RectF rectF = wwcVar.n;
                RectF rectF2 = wwcVar.o;
                if (!wwcVar.v) {
                    wwcVar.e();
                    float interpolation = wwcVar.k.getInterpolation(Math.min(1.0f, floatValue4 * 2.0f));
                    j22 j22Var = wwcVar.c;
                    if (j22Var != null) {
                        j22Var.V0(interpolation);
                    } else {
                        wwcVar.b.setTranslationY(view.getHeight() * interpolation);
                    }
                    if (wwcVar.p != null && !rectF2.isEmpty()) {
                        rl1 L6 = wwcVar.e.L6(wwcVar.f);
                        rl1 rl1Var = wwcVar.p;
                        if (L6 != rl1Var) {
                            rl1Var.J0.i(false);
                            wwcVar.p = L6;
                        } else {
                            L6 = rl1Var;
                        }
                        if (L6 != null && !wwcVar.s) {
                            L6.J0.i(true);
                            fuc fucVar = wwcVar.p.J0.m;
                            if (fucVar != null && fucVar.isAttachedToWindow()) {
                                rectF2.set(wwcVar.c(fucVar));
                                wwcVar.r = floatValue4;
                                float max = Math.max(0.0f, Math.min(1.0f, (floatValue4 - 0.25f) / 0.5f));
                                float B = nsb.B(max, 2.0f, 3.0f, max * max);
                                ixcVar.setAlpha((1.0f - B) * wwcVar.l);
                                uwcVar.setAlpha(B);
                                wwcVar.d();
                                float f = 1.0f - floatValue4;
                                float centerX = ((rectF2.centerX() - rectF.centerX()) * 0.35f) + rectF.centerX();
                                float min = Math.min(rectF.centerY(), rectF2.centerY()) - gl.M(150.0f);
                                float f2 = f * f;
                                float f3 = f * 2.0f * floatValue4;
                                float f4 = floatValue4 * floatValue4;
                                float centerX2 = (rectF2.centerX() * f4) + (centerX * f3) + (rectF.centerX() * f2);
                                float centerY = (rectF2.centerY() * f4) + (f3 * min) + (rectF.centerY() * f2);
                                wwcVar.b(centerX2, centerY, ((rectF2.width() - rectF.width()) * floatValue4) + rectF.width());
                                if (floatValue4 < 0.92f) {
                                    wwcVar.j.g(centerX2, centerY);
                                }
                                wwcVar.h.invalidate();
                                return;
                            }
                            rectF2.setEmpty();
                            ixcVar.setAlpha(0.0f);
                            uwcVar.setAlpha(0.0f);
                            return;
                        }
                        rectF2.setEmpty();
                        ixcVar.setAlpha(0.0f);
                        uwcVar.setAlpha(0.0f);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                ixc ixcVar2 = (ixc) obj;
                ixcVar2.j0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ixcVar2.b();
                return;
            case 18:
                ((vxc) obj).n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 19:
                uyc uycVar = (uyc) obj;
                uycVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uycVar.invalidate();
                return;
            case 20:
                wyc wycVar = (wyc) obj;
                Float f5 = (Float) valueAnimator.getAnimatedValue();
                wycVar.w = f5.floatValue();
                wycVar.f.a(f5);
                View view3 = wycVar.a;
                view3.setAlpha(1.0f - wyc.c(0.05f, 0.45f, wycVar.w));
                view3.setScaleX(1.0f - (wycVar.w * 0.06f));
                EditTextBoldCursor editTextBoldCursor = wycVar.b;
                editTextBoldCursor.setAlpha(wyc.c(0.3f, 0.9f, wycVar.w));
                editTextBoldCursor.setTranslationX((1.0f - wycVar.w) * m00.d(80.0f, wycVar.getWidth(), 0));
                wycVar.invalidate();
                return;
            case 21:
                ((nzc) obj).x0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 22:
                mzc mzcVar = (mzc) obj;
                mzcVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mzcVar.c();
                return;
            case 23:
                a0d a0dVar = (a0d) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                RectF rectF3 = a0dVar.n;
                RectF rectF4 = a0dVar.o;
                if (!a0dVar.s) {
                    a0dVar.e();
                    float interpolation2 = a0dVar.k.getInterpolation(Math.min(1.0f, floatValue5 * 2.0f));
                    j22 j22Var2 = a0dVar.a;
                    if (j22Var2 != null) {
                        j22Var2.V0(interpolation2);
                    } else {
                        a0dVar.c.setTranslationY(view2.getHeight() * interpolation2);
                    }
                    if (a0dVar.p != null && !rectF4.isEmpty()) {
                        ixc pendingDiamond = a0dVar.p.getPendingDiamond();
                        if (pendingDiamond != null) {
                            o7c o7cVar = a0dVar.p;
                            TL_wallet.walletTransaction wallettransaction = a0dVar.f;
                            TL_wallet.walletTransaction wallettransaction2 = o7cVar.W;
                            if (wallettransaction2 != null && m7c.j(wallettransaction2, wallettransaction) && pendingDiamond.isAttachedToWindow()) {
                                rectF4.set(a0dVar.d(pendingDiamond));
                            }
                        }
                        float f6 = 1.0f - floatValue5;
                        float centerX3 = ((rectF4.centerX() - rectF3.centerX()) * 0.35f) + rectF3.centerX();
                        float min2 = Math.min(rectF3.centerY(), rectF4.centerY()) - gl.M(150.0f);
                        float f7 = f6 * f6;
                        float f8 = f6 * 2.0f * floatValue5;
                        float f9 = floatValue5 * floatValue5;
                        float centerX4 = (rectF4.centerX() * f9) + (centerX3 * f8) + (rectF3.centerX() * f7);
                        float centerY2 = (rectF4.centerY() * f9) + (f8 * min2) + (rectF3.centerY() * f7);
                        a0dVar.c(centerX4, centerY2, ((rectF4.width() - rectF3.width()) * floatValue5) + rectF3.width());
                        if (floatValue5 < 0.92f) {
                            a0dVar.j.g(centerX4, centerY2);
                        }
                        a0dVar.h.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 24:
                u2d u2dVar = (u2d) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u2dVar.V = floatValue6;
                u2dVar.W.setAlpha(floatValue6);
                u2dVar.invalidate();
                return;
            default:
                vt vtVar = (vt) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vtVar.b0 = floatValue7;
                vtVar.j(floatValue7);
                vtVar.c0.setAlpha(vtVar.b0);
                vtVar.S.setTranslationX(gl.M(56.0f) * vtVar.b0);
                vtVar.P.setTranslationX(gl.M(112.0f) * vtVar.b0);
                vtVar.invalidate();
                return;
        }
    }
}
