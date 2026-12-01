package defpackage;

import android.content.Context;
public final class w04 extends k34 {
    public final w34 I;

    public w04(w34 w34Var, Context context) {
        super(w34Var, context, 1);
        this.I = w34Var;
    }

    @Override
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.I.K.invalidate();
        }
    }
}
