package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
public final class y29 extends cs4 {
    public final a0a b;
    public final wq3 c;
    public final AtomicBoolean d;

    public y29(a0a a0aVar) {
        super(a0aVar);
        this.b = a0aVar;
        this.c = new wq3();
        this.d = new AtomicBoolean(false);
    }

    @Override
    public final void a(long j, int i, int i2, int i3, o9c o9cVar) {
        h().a(j, i, i2, i3, o9cVar);
    }

    @Override
    public final void b(r48 r48Var, int i, int i2) {
        h().b(r48Var, i, i2);
    }

    @Override
    public final int c(d93 d93Var, int i, boolean z) {
        return h().c(d93Var, i, z);
    }

    @Override
    public final void e(int i, r48 r48Var) {
        h().e(i, r48Var);
    }

    @Override
    public final int f(d93 d93Var, int i, boolean z) {
        return h().f(d93Var, i, z);
    }

    public final p9c h() {
        if (this.d.get()) {
            return this.c;
        }
        return this.b;
    }
}
