package defpackage;

import android.content.Context;
public final class w14 extends k44 {
    public final w44 I;

    public w14(w44 w44Var, Context context) {
        super(w44Var, context, 1);
        this.I = w44Var;
    }

    @Override
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.I.K.invalidate();
        }
    }
}
