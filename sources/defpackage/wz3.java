package defpackage;

import android.content.Context;
public final class wz3 extends df0 {
    public final zz3 H;

    public wz3(zz3 zz3Var, Context context) {
        super(context);
        this.H = zz3Var;
    }

    @Override
    public final void invalidate() {
        if (lk5.b(this)) {
            return;
        }
        super.invalidate();
        this.H.f();
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (lk5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
