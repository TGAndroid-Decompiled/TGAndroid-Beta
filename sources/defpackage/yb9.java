package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
public final class yb9 extends sw4 {
    public final m9a b;
    public final eu3 c;
    public final AtomicBoolean d;

    public yb9(m9a m9aVar) {
        super(m9aVar);
        this.b = m9aVar;
        this.c = new eu3();
        this.d = new AtomicBoolean(false);
    }

    @Override
    public final void a(long j, int i, int i2, int i3, qkc qkcVar) {
        h().a(j, i, i2, i3, qkcVar);
    }

    @Override
    public final void b(jd8 jd8Var, int i, int i2) {
        h().b(jd8Var, i, i2);
    }

    @Override
    public final int c(ab3 ab3Var, int i, boolean z) {
        return h().c(ab3Var, i, z);
    }

    @Override
    public final void e(int i, jd8 jd8Var) {
        h().e(i, jd8Var);
    }

    @Override
    public final int f(ab3 ab3Var, int i, boolean z) {
        return h().f(ab3Var, i, z);
    }

    public final rkc h() {
        if (this.d.get()) {
            return this.c;
        }
        return this.b;
    }
}
