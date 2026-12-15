package defpackage;
public final class x1c implements x1a {
    public final x1a a;
    public final long b;

    public x1c(x1a x1aVar, long j) {
        this.a = x1aVar;
        this.b = j;
    }

    @Override
    public final int a() {
        return this.a.a();
    }

    @Override
    public final void b() {
        this.a.b();
    }

    @Override
    public final boolean j() {
        return this.a.j();
    }

    @Override
    public final int o(long j) {
        return this.a.o(j - this.b);
    }

    @Override
    public final int t(qq4 qq4Var, nc3 nc3Var, int i) {
        int t = this.a.t(qq4Var, nc3Var, i);
        if (t == -4) {
            nc3Var.e += this.b;
        }
        return t;
    }
}
