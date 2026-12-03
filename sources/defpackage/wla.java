package defpackage;

import android.content.Context;
import android.widget.ImageView;
public final class wla extends pna {
    public final uoa Q;

    public wla(uoa uoaVar, Context context) {
        super(context);
        this.Q = uoaVar;
    }

    @Override
    public final void setTranslationX(float f) {
        pna pnaVar;
        int i;
        float translationX = getTranslationX();
        super.setTranslationX(f);
        uoa uoaVar = this.Q;
        pna[] pnaVarArr = uoaVar.n0;
        if (pnaVarArr[0] == this) {
            float f2 = translationX - f;
            f25 f25Var = uoaVar.j2;
            if (f25Var != null) {
                float f3 = uoaVar.k2 + f2;
                uoaVar.k2 = f3;
                int i2 = (int) f3;
                if (i2 != 0) {
                    uoaVar.k2 = f3 - i2;
                    f25Var.h(i2, 0);
                }
            }
        }
        if (uoaVar.j1 && (pnaVar = pnaVarArr[0]) == this) {
            float abs = Math.abs(pnaVar.getTranslationX()) / pnaVarArr[0].getMeasuredWidth();
            uoaVar.k1(abs, pnaVarArr[1].F);
            if (uoaVar.s()) {
                byte b = uoaVar.A0;
                if (b == 2) {
                    uoaVar.r0 = 1.0f - abs;
                } else if (b == 1) {
                    uoaVar.r0 = abs;
                }
                uoaVar.P1(abs);
                float W = uoaVar.W(abs);
                uoaVar.s0 = W;
                ImageView imageView = uoaVar.u0;
                if (W != 0.0f && uoaVar.s() && !uoaVar.n0()) {
                    i = 0;
                } else {
                    i = 4;
                }
                imageView.setVisibility(i);
            } else {
                uoaVar.r0 = 0.0f;
            }
            uoaVar.L1(false);
        }
        uoaVar.D();
        vl3 vl3Var = uoaVar.S0;
        if (vl3Var != null) {
            vl3Var.setTranslationY(uoaVar.Q1);
        }
    }
}
