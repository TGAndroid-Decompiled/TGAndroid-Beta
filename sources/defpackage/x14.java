package defpackage;

import android.content.Context;
public final class x14 extends g44 {
    public final s44 I;

    public x14(s44 s44Var, Context context) {
        super(s44Var, context, 2);
        this.I = s44Var;
    }

    @Override
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            this.I.h0.invalidate();
        }
    }
}
