package defpackage;

import android.view.Surface;
public final class wx9 implements ty9 {
    public final hy9 a;

    public wx9(hy9 hy9Var) {
        this.a = hy9Var;
    }

    @Override
    public final void a(int i, int i2) {
        ul.e3(new au(this, i / i2, (byte) 4));
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final Surface getSurface() {
        return this.a.r0;
    }
}
