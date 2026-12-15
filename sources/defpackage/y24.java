package defpackage;

import android.content.Context;
public final class y24 extends a54 {
    public final m54 I;

    public y24(m54 m54Var, Context context) {
        super(m54Var, context, 0);
        this.I = m54Var;
    }

    @Override
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.I.y0.invalidate();
        }
    }
}
