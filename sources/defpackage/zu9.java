package defpackage;

import android.view.Surface;
public final class zu9 implements hw9 {
    public final av9 a;
    public final hw9 b;

    public zu9(av9 av9Var, hw9 hw9Var) {
        this.a = av9Var;
        this.b = hw9Var;
    }

    @Override
    public final void a(int i, int i2) {
        if (this.a.W != i || this.a.X != i2) {
            this.a.W = i;
            this.a.X = i2;
            gl.d3(new r89(this, (byte) 26));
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
