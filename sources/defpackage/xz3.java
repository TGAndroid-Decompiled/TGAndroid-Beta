package defpackage;

import android.content.Context;
public final class xz3 extends l24 {
    public final x24 I;

    public xz3(x24 x24Var, Context context) {
        super(x24Var, context, 1);
        this.I = x24Var;
    }

    @Override
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.I.K.invalidate();
        }
    }
}
