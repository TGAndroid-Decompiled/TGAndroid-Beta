package defpackage;

import android.content.Context;
public final class zz3 extends ne0 {
    public final c04 H;

    public zz3(c04 c04Var, Context context) {
        super(context);
        this.H = c04Var;
    }

    @Override
    public final void invalidate() {
        if (rl5.b(this)) {
            return;
        }
        super.invalidate();
        this.H.f();
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (rl5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
