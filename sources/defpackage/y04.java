package defpackage;

import android.content.Context;
public final class y04 extends h34 {
    public final t34 I;

    public y04(t34 t34Var, Context context) {
        super(t34Var, context, 2);
        this.I = t34Var;
    }

    @Override
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            this.I.h0.invalidate();
        }
    }
}
