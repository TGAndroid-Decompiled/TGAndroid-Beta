package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class zgd implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public zgd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ahd ahdVar = (ahd) obj;
                ahdVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ahdVar.invalidate();
                return;
            case 1:
                chd chdVar = (chd) obj;
                Float f = (Float) valueAnimator.getAnimatedValue();
                chdVar.w = f.floatValue();
                chdVar.f.a(f);
                View view = chdVar.a;
                view.setAlpha(1.0f - chd.c(0.05f, 0.45f, chdVar.w));
                view.setScaleX(1.0f - (chdVar.w * 0.06f));
                EditTextBoldCursor editTextBoldCursor = chdVar.b;
                editTextBoldCursor.setAlpha(chd.c(0.3f, 0.9f, chdVar.w));
                editTextBoldCursor.setTranslationX((1.0f - chdVar.w) * y50.d(80.0f, chdVar.getWidth(), 0));
                chdVar.invalidate();
                return;
            case 2:
                ((thd) obj).G0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 3:
                shd shdVar = (shd) obj;
                shdVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                shdVar.c();
                return;
            case 4:
                gid gidVar = (gid) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                RectF rectF = gidVar.n;
                RectF rectF2 = gidVar.o;
                if (!gidVar.s) {
                    gidVar.e();
                    float interpolation = gidVar.k.getInterpolation(Math.min(1.0f, floatValue * 2.0f));
                    a52 a52Var = gidVar.a;
                    if (a52Var != null) {
                        a52Var.V0(interpolation);
                    } else {
                        View view2 = gidVar.c;
                        view2.setTranslationY(view2.getHeight() * interpolation);
                    }
                    if (gidVar.p != null && !rectF2.isEmpty()) {
                        ofd pendingDiamond = gidVar.p.getPendingDiamond();
                        if (pendingDiamond != null) {
                            inc incVar = gidVar.p;
                            TL_wallet.walletTransaction wallettransaction = gidVar.f;
                            TL_wallet.walletTransaction wallettransaction2 = incVar.c0;
                            if (wallettransaction2 != null && gnc.j(wallettransaction2, wallettransaction) && pendingDiamond.isAttachedToWindow()) {
                                rectF2.set(gidVar.d(pendingDiamond));
                            }
                        }
                        float f2 = 1.0f - floatValue;
                        float centerX = ((rectF2.centerX() - rectF.centerX()) * 0.35f) + rectF.centerX();
                        float min = Math.min(rectF.centerY(), rectF2.centerY()) - cn.M(150.0f);
                        float f3 = f2 * f2;
                        float f4 = f2 * 2.0f * floatValue;
                        float f5 = floatValue * floatValue;
                        float centerX2 = (rectF2.centerX() * f5) + (centerX * f4) + (rectF.centerX() * f3);
                        float f6 = f4 * min;
                        float centerY = (rectF2.centerY() * f5) + f6 + (rectF.centerY() * f3);
                        gidVar.c(centerX2, centerY, ((rectF2.width() - rectF.width()) * floatValue) + rectF.width());
                        if (floatValue < 0.92f) {
                            gidVar.j.g(centerX2, centerY);
                        }
                        gidVar.h.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                eld eldVar = (eld) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eldVar.b0 = floatValue2;
                eldVar.c0.setAlpha(floatValue2);
                eldVar.invalidate();
                return;
            default:
                vv vvVar = (vv) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vvVar.e0 = floatValue3;
                vvVar.j(floatValue3);
                vvVar.f0.setAlpha(vvVar.e0);
                vvVar.V.setTranslationX(cn.M(56.0f) * vvVar.e0);
                vvVar.S.setTranslationX(cn.M(112.0f) * vvVar.e0);
                vvVar.invalidate();
                return;
        }
    }
}
