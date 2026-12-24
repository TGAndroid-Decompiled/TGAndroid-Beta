package defpackage;

import android.content.Context;
public final class w64 extends d94 {
    public final p94 L;

    public w64(p94 p94Var, Context context) {
        super(p94Var, context, 2);
        this.L = p94Var;
    }

    @Override
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            this.L.k0.invalidate();
        }
    }
}
