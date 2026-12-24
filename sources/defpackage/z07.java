package defpackage;

import android.os.Trace;
public final class z07 implements i3d {
    public final k07 a;
    public final int b;
    public final c17 c;

    public z07(c17 c17Var, k07 k07Var, int i, long j) {
        this.c = c17Var;
        this.a = k07Var;
        this.b = i;
    }

    @Override
    public final void a(long j) {
        this.c.S0(this.a, this.b, j);
    }

    @Override
    public final void b() {
        Trace.beginSection("dropVideoBuffer");
        this.a.f(this.b);
        Trace.endSection();
        this.c.Y0(0, 1);
    }
}
