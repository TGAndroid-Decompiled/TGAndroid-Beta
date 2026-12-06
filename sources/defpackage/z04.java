package defpackage;

import android.content.Context;
public final class z04 extends gf0 {
    public final c14 H;

    public z04(c14 c14Var, Context context) {
        super(context);
        this.H = c14Var;
    }

    @Override
    public final void invalidate() {
        if (an5.b(this)) {
            return;
        }
        super.invalidate();
        this.H.f();
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (an5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
