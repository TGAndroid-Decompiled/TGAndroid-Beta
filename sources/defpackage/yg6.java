package defpackage;

import android.content.Context;
public final class yg6 extends n19 {
    public final kh6 a0;

    public yg6(kh6 kh6Var, Context context, krd krdVar) {
        super(krdVar, context, true);
        this.a0 = kh6Var;
    }

    @Override
    public final void invalidate() {
        if (this.a0.Z1) {
            return;
        }
        super.invalidate();
    }
}
