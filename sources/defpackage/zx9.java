package defpackage;

import android.view.Surface;
public final class zx9 implements fz9 {
    public final ay9 a;
    public final fz9 b;

    public zx9(ay9 ay9Var, fz9 fz9Var) {
        this.a = ay9Var;
        this.b = fz9Var;
    }

    @Override
    public final void a(int i, int i2) {
        if (this.a.W != i || this.a.X != i2) {
            this.a.W = i;
            this.a.X = i2;
            am.f3(new mw9(this, (byte) 4));
        }
        this.b.a(i, i2);
    }

    @Override
    public final boolean b() {
        return this.b.b();
    }

    @Override
    public final Surface getSurface() {
        return this.b.getSurface();
    }
}
