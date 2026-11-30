package defpackage;

import android.content.Context;
public final class yd5 extends xpa {
    public float N0;
    public final int O0;
    public final be5 P0;

    public yd5(be5 be5Var, Context context, int i) {
        super(context);
        this.P0 = be5Var;
        this.O0 = i;
    }

    @Override
    public final float getAlpha() {
        return this.N0;
    }

    @Override
    public final void setAlpha(float f) {
        this.N0 = f;
        be5 be5Var = this.P0;
        xpa[] xpaVarArr = be5Var.d;
        if (this.O0 == 4) {
            float fullAlpha = xpaVarArr[4].getFullAlpha();
            if (be5Var.c()) {
                float f2 = be5Var.f0;
                if (f2 > 0.0f) {
                    super.setAlpha(1.0f - f2);
                    return;
                }
            }
            if (fullAlpha > 0.0f) {
                super.setAlpha(Math.max(f, fullAlpha));
                return;
            } else {
                super.setAlpha(f);
                return;
            }
        }
        super.setAlpha((1.0f - xpaVarArr[4].getFullAlpha()) * f);
    }

    @Override
    public final void setFullAlpha(float f) {
        super.setFullAlpha(f);
        int i = 0;
        while (true) {
            xpa[] xpaVarArr = this.P0.d;
            if (i < xpaVarArr.length) {
                xpa xpaVar = xpaVarArr[i];
                xpaVar.setAlpha(xpaVar.getAlpha());
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void setTranslationY(float f) {
        if (this.O0 == 4 && getFullAlpha() > 0.0f) {
            f = 0.0f;
        }
        super.setTranslationY(f);
    }
}
