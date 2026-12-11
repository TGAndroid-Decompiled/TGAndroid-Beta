package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
public final class z2d implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public z2d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                c3d c3dVar = (c3d) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                RectF rectF = c3dVar.n;
                RectF rectF2 = c3dVar.o;
                if (!c3dVar.s) {
                    c3dVar.e();
                    float interpolation = c3dVar.k.getInterpolation(Math.min(1.0f, floatValue * 2.0f));
                    b32 b32Var = c3dVar.a;
                    if (b32Var != null) {
                        b32Var.V0(interpolation);
                    } else {
                        View view = c3dVar.c;
                        view.setTranslationY(view.getHeight() * interpolation);
                    }
                    if (c3dVar.p != null && !rectF2.isEmpty()) {
                        m0d pendingDiamond = c3dVar.p.getPendingDiamond();
                        if (pendingDiamond != null) {
                            rac racVar = c3dVar.p;
                            TL_wallet.walletTransaction wallettransaction = c3dVar.f;
                            TL_wallet.walletTransaction wallettransaction2 = racVar.W;
                            if (wallettransaction2 != null && pac.j(wallettransaction2, wallettransaction) && pendingDiamond.isAttachedToWindow()) {
                                rectF2.set(c3dVar.d(pendingDiamond));
                            }
                        }
                        float f = 1.0f - floatValue;
                        float centerX = ((rectF2.centerX() - rectF.centerX()) * 0.35f) + rectF.centerX();
                        float min = Math.min(rectF.centerY(), rectF2.centerY()) - am.M(150.0f);
                        float f2 = f * f;
                        float f3 = f * 2.0f * floatValue;
                        float f4 = floatValue * floatValue;
                        float centerX2 = (rectF2.centerX() * f4) + (centerX * f3) + (rectF.centerX() * f2);
                        float f5 = f3 * min;
                        float centerY = (rectF2.centerY() * f4) + f5 + (rectF.centerY() * f2);
                        c3dVar.c(centerX2, centerY, ((rectF2.width() - rectF.width()) * floatValue) + rectF.width());
                        if (floatValue < 0.92f) {
                            c3dVar.j.g(centerX2, centerY);
                        }
                        c3dVar.h.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                a6d a6dVar = (a6d) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a6dVar.V = floatValue2;
                a6dVar.W.setAlpha(floatValue2);
                a6dVar.invalidate();
                return;
            default:
                su suVar = (su) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                suVar.b0 = floatValue3;
                suVar.j(floatValue3);
                suVar.c0.setAlpha(suVar.b0);
                suVar.S.setTranslationX(am.M(56.0f) * suVar.b0);
                suVar.P.setTranslationX(am.M(112.0f) * suVar.b0);
                suVar.invalidate();
                return;
        }
    }
}
