package defpackage;

import android.content.Context;
public final class zf5 extends gta {
    public float O0;
    public final int P0;
    public final cg5 Q0;

    public zf5(cg5 cg5Var, Context context, int i) {
        super(context);
        this.Q0 = cg5Var;
        this.P0 = i;
    }

    @Override
    public final float getAlpha() {
        return this.O0;
    }

    @Override
    public final void setAlpha(float f) {
        this.O0 = f;
        cg5 cg5Var = this.Q0;
        gta[] gtaVarArr = cg5Var.d;
        if (this.P0 == 4) {
            float fullAlpha = gtaVarArr[4].getFullAlpha();
            if (cg5Var.c()) {
                float f2 = cg5Var.f0;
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
        super.setAlpha((1.0f - gtaVarArr[4].getFullAlpha()) * f);
    }

    @Override
    public final void setFullAlpha(float f) {
        super.setFullAlpha(f);
        int i = 0;
        while (true) {
            gta[] gtaVarArr = this.Q0.d;
            if (i < gtaVarArr.length) {
                gta gtaVar = gtaVarArr[i];
                gtaVar.setAlpha(gtaVar.getAlpha());
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void setTranslationY(float f) {
        if (this.P0 == 4 && getFullAlpha() > 0.0f) {
            f = 0.0f;
        }
        super.setTranslationY(f);
    }
}
