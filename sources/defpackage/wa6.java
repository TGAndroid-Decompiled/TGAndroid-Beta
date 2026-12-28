package defpackage;

import android.content.Context;
public final class wa6 extends ct8 {
    public final gb6 a0;

    public wa6(gb6 gb6Var, Context context, wie wieVar) {
        super(wieVar, context, true);
        this.a0 = gb6Var;
    }

    @Override
    public final void invalidate() {
        if (this.a0.Z1) {
            return;
        }
        super.invalidate();
    }
}
