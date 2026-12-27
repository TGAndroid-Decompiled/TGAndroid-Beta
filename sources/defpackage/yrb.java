package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.Utilities;
public final class yrb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public yrb(Object obj, byte b) {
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
                esb esbVar = (esb) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                esbVar.H = floatValue;
                t1 t1Var = esbVar.c;
                t1Var.setAlpha(floatValue);
                t1Var.setScaleX(an.V1(0.9f, 1.0f, esbVar.H));
                t1Var.setScaleY(an.V1(0.9f, 1.0f, esbVar.H));
                esbVar.b.invalidate();
                return;
            case 1:
                qsb qsbVar = (qsb) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qsbVar.r = floatValue2;
                qhe qheVar = qsbVar.y;
                if (qheVar != null) {
                    qheVar.a(Float.valueOf(Utilities.i(floatValue2, 1.0f, -1.0f)));
                }
                qsbVar.a.invalidate();
                return;
            case 2:
                ((ktb) obj).y.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 3:
                ((mtb) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 4:
                iyb iybVar = (iyb) obj;
                iybVar.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iybVar.a.invalidate();
                return;
            case 5:
                cqd cqdVar = (cqd) obj;
                cqdVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cqdVar.C.invalidate();
                return;
            case 6:
                fsd fsdVar = (fsd) obj;
                fsdVar.getClass();
                fsdVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fsdVar.getTextView().setAlpha(fsdVar.I);
                fsdVar.requestLayout();
                fsdVar.invalidate();
                return;
            case 7:
                jud judVar = (jud) obj;
                judVar.getClass();
                judVar.t1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                judVar.C0.invalidate();
                judVar.H0.invalidate();
                judVar.W1.setAlpha(judVar.t1);
                judVar.V1.invalidate();
                judVar.f1();
                return;
            case 8:
                jud judVar2 = ((ytd) obj).a;
                judVar2.t1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                judVar2.C0.invalidate();
                judVar2.H0.invalidate();
                judVar2.W1.setAlpha(judVar2.t1);
                judVar2.V1.invalidate();
                judVar2.f1();
                return;
            case 9:
                lud ludVar = (lud) ((ds3) ((jb) obj).b).b;
                ludVar.getTransitionParams().N1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ludVar.invalidate();
                return;
            case 10:
                wud wudVar = (wud) obj;
                wudVar.Q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wudVar.invalidate();
                return;
            case 11:
                d1e d1eVar = (d1e) obj;
                d1eVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int childCount = d1eVar.a.getChildCount();
                while (i2 < childCount) {
                    int U = RecyclerView.U(d1eVar.a.getChildAt(i2));
                    int i3 = d1eVar.d.e;
                    if (U >= i3 && i3 > 0) {
                        d1eVar.a.getChildAt(i2).setAlpha(d1eVar.I);
                    } else {
                        d1eVar.a.getChildAt(i2).setAlpha(1.0f);
                    }
                    i2++;
                }
                return;
            case 12:
                y1e y1eVar = (y1e) obj;
                y1eVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y1eVar.invalidate();
                return;
            case 13:
                u3e u3eVar = (u3e) obj;
                u3eVar.getClass();
                u3eVar.e1(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 14:
                r3e r3eVar = (r3e) obj;
                r3eVar.n5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r3eVar.n0();
                return;
            case 15:
                ((s3e) obj).setViewsOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 16:
                m5e m5eVar = (m5e) obj;
                m5eVar.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m5eVar.m();
                return;
            case 17:
                ((m6e) obj).g(valueAnimator);
                return;
            case 18:
                y9e y9eVar = (y9e) obj;
                y9eVar.f0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y9eVar.invalidate();
                return;
            case 19:
                ((ybe) obj).D0(valueAnimator);
                return;
            case 20:
                mee meeVar = (mee) obj;
                meeVar.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                meeVar.f0 = valueAnimator.getAnimatedFraction();
                meeVar.invalidate();
                return;
            case 21:
                vge vgeVar = (vge) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vgeVar.b = floatValue3;
                vgeVar.setTranslationY(floatValue3);
                return;
            case 22:
                epe epeVar = (epe) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                epeVar.setAnimationIdicatorProgress(floatValue4);
                dpe dpeVar = epeVar.H;
                if (dpeVar != null) {
                    dpeVar.a(floatValue4);
                    return;
                }
                return;
            case 23:
                gqe gqeVar = (gqe) obj;
                gqeVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gqeVar.invalidate();
                return;
            case 24:
                yqe yqeVar = (yqe) obj;
                yqeVar.B0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yqeVar.x();
                return;
            case 25:
                sre sreVar = (sre) obj;
                sreVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sreVar.b.invalidate();
                return;
            case 26:
                exe exeVar = (exe) obj;
                exeVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                exeVar.invalidate();
                return;
            case 27:
                nxe nxeVar = (nxe) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nxeVar.c.setRotationY(floatValue5);
                if (floatValue5 <= 90.0f) {
                    z = false;
                }
                FrameLayout frameLayout = nxeVar.d;
                if (z) {
                    i = 4;
                } else {
                    i = 0;
                }
                frameLayout.setVisibility(i);
                FrameLayout frameLayout2 = nxeVar.e;
                if (!z) {
                    i2 = 4;
                }
                frameLayout2.setVisibility(i2);
                return;
            case 28:
                kye kyeVar = (kye) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iye iyeVar = kyeVar.q;
                vye vyeVar = kyeVar.i;
                RectF rectF = kyeVar.n;
                RectF rectF2 = kyeVar.o;
                if (!kyeVar.v) {
                    kyeVar.e();
                    float interpolation = kyeVar.k.getInterpolation(Math.min(1.0f, floatValue6 * 2.0f));
                    t42 t42Var = kyeVar.c;
                    if (t42Var != null) {
                        t42Var.V0(interpolation);
                    } else {
                        kyeVar.b.setTranslationY(view.getHeight() * interpolation);
                    }
                    if (kyeVar.p != null && !rectF2.isEmpty()) {
                        jk2 W6 = kyeVar.e.W6(kyeVar.f);
                        jk2 jk2Var = kyeVar.p;
                        if (W6 != jk2Var) {
                            jk2Var.H0.q(false);
                            kyeVar.p = W6;
                        } else {
                            W6 = jk2Var;
                        }
                        if (W6 != null && !kyeVar.s) {
                            W6.H0.q(true);
                            sve sveVar = kyeVar.p.H0.m;
                            if (sveVar != null && sveVar.isAttachedToWindow()) {
                                rectF2.set(kyeVar.c(sveVar));
                                kyeVar.r = floatValue6;
                                float j = sw2.j(floatValue6, 0.25f, 0.5f, 1.0f, 0.0f);
                                float B = ayb.B(j, 2.0f, 3.0f, j * j);
                                vyeVar.setAlpha((1.0f - B) * kyeVar.l);
                                iyeVar.setAlpha(B);
                                kyeVar.d();
                                float f = 1.0f - floatValue6;
                                float centerX = ((rectF2.centerX() - rectF.centerX()) * 0.35f) + rectF.centerX();
                                float min = Math.min(rectF.centerY(), rectF2.centerY()) - an.M(150.0f);
                                float f2 = f * f;
                                float f3 = f * 2.0f * floatValue6;
                                float f4 = floatValue6 * floatValue6;
                                float centerX2 = (rectF2.centerX() * f4) + (centerX * f3) + (rectF.centerX() * f2);
                                float centerY = (rectF2.centerY() * f4) + (f3 * min) + (rectF.centerY() * f2);
                                kyeVar.b(centerX2, centerY, ((rectF2.width() - rectF.width()) * floatValue6) + rectF.width());
                                if (floatValue6 < 0.92f) {
                                    kyeVar.j.g(centerX2, centerY);
                                }
                                kyeVar.h.invalidate();
                                return;
                            }
                            rectF2.setEmpty();
                            vyeVar.setAlpha(0.0f);
                            iyeVar.setAlpha(0.0f);
                            return;
                        }
                        rectF2.setEmpty();
                        vyeVar.setAlpha(0.0f);
                        iyeVar.setAlpha(0.0f);
                        return;
                    }
                    return;
                }
                return;
            default:
                vye vyeVar2 = (vye) obj;
                vyeVar2.m0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vyeVar2.b();
                return;
        }
    }
}
