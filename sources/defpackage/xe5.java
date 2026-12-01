package defpackage;

import android.content.Context;
public final class xe5 extends dra {
    public float N0;
    public final int O0;
    public final af5 P0;

    public xe5(af5 af5Var, Context context, int i) {
        super(context);
        this.P0 = af5Var;
        this.O0 = i;
    }

    @Override
    public final float getAlpha() {
        return this.N0;
    }

    @Override
    public final void setAlpha(float f) {
        this.N0 = f;
        af5 af5Var = this.P0;
        dra[] draVarArr = af5Var.d;
        if (this.O0 == 4) {
            float fullAlpha = draVarArr[4].getFullAlpha();
            if (af5Var.c()) {
                float f2 = af5Var.f0;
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
        super.setAlpha((1.0f - draVarArr[4].getFullAlpha()) * f);
    }

    @Override
    public final void setFullAlpha(float f) {
        super.setFullAlpha(f);
        int i = 0;
        while (true) {
            dra[] draVarArr = this.P0.d;
            if (i < draVarArr.length) {
                dra draVar = draVarArr[i];
                draVar.setAlpha(draVar.getAlpha());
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
