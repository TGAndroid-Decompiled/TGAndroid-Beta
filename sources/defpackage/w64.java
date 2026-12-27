package defpackage;

import android.content.Context;
public final class w64 extends x84 {
    public final j94 L;

    public w64(j94 j94Var, Context context) {
        super(j94Var, context, 0);
        this.L = j94Var;
    }

    @Override
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.L.B0.invalidate();
        }
    }
}
