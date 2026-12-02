package defpackage;

import android.content.Context;
public final class w14 extends f44 {
    public final r44 I;

    public w14(r44 r44Var, Context context) {
        super(r44Var, context, 2);
        this.I = r44Var;
    }

    @Override
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            this.I.h0.invalidate();
        }
    }
}
