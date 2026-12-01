package defpackage;

import android.content.Context;
public final class we5 extends ara {
    public float N0;
    public final int O0;
    public final ze5 P0;

    public we5(ze5 ze5Var, Context context, int i) {
        super(context);
        this.P0 = ze5Var;
        this.O0 = i;
    }

    @Override
    public final float getAlpha() {
        return this.N0;
    }

    @Override
    public final void setAlpha(float f) {
        this.N0 = f;
        ze5 ze5Var = this.P0;
        ara[] araVarArr = ze5Var.d;
        if (this.O0 == 4) {
            float fullAlpha = araVarArr[4].getFullAlpha();
            if (ze5Var.c()) {
                float f2 = ze5Var.f0;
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
        super.setAlpha((1.0f - araVarArr[4].getFullAlpha()) * f);
    }

    @Override
    public final void setFullAlpha(float f) {
        super.setFullAlpha(f);
        int i = 0;
        while (true) {
            ara[] araVarArr = this.P0.d;
            if (i < araVarArr.length) {
                ara araVar = araVarArr[i];
                araVar.setAlpha(araVar.getAlpha());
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
