package defpackage;

import android.view.Surface;
public final class xu9 implements pv9 {
    public final ev9 a;

    public xu9(ev9 ev9Var) {
        this.a = ev9Var;
    }

    @Override
    public final void a(int i, int i2) {
        pm.h3(new tu(this, i / i2, (byte) 5));
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final Surface getSurface() {
        return this.a.u0;
    }
}
