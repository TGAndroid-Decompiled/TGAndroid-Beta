package defpackage;

import android.content.Context;
public final class z14 extends m44 {
    public final y44 I;

    public z14(y44 y44Var, Context context) {
        super(y44Var, context, 1);
        this.I = y44Var;
    }

    @Override
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.I.K.invalidate();
        }
    }
}
