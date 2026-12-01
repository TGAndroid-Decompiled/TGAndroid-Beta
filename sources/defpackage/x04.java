package defpackage;

import android.content.Context;
public final class x04 extends l34 {
    public final x34 I;

    public x04(x34 x34Var, Context context) {
        super(x34Var, context, 1);
        this.I = x34Var;
    }

    @Override
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.I.K.invalidate();
        }
    }
}
