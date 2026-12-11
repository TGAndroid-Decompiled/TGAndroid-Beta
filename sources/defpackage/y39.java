package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
public final class y39 extends gs4 {
    public final m0a b;
    public final yq3 c;
    public final AtomicBoolean d;

    public y39(m0a m0aVar) {
        super(m0aVar);
        this.b = m0aVar;
        this.c = new yq3();
        this.d = new AtomicBoolean(false);
    }

    @Override
    public final void a(long j, int i, int i2, int i3, cac cacVar) {
        h().a(j, i, i2, i3, cacVar);
    }

    @Override
    public final void b(o58 o58Var, int i, int i2) {
        h().b(o58Var, i, i2);
    }

    @Override
    public final int c(g93 g93Var, int i, boolean z) {
        return h().c(g93Var, i, z);
    }

    @Override
    public final void e(int i, o58 o58Var) {
        h().e(i, o58Var);
    }

    @Override
    public final int f(g93 g93Var, int i, boolean z) {
        return h().f(g93Var, i, z);
    }

    public final dac h() {
        if (this.d.get()) {
            return this.c;
        }
        return this.b;
    }
}
