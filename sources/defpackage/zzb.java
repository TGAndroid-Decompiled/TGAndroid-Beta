package defpackage;
public final class zzb implements o0a {
    public final o0a a;
    public final long b;

    public zzb(o0a o0aVar, long j) {
        this.a = o0aVar;
        this.b = j;
    }

    @Override
    public final int a() {
        return this.a.a();
    }

    @Override
    public final void f() {
        this.a.f();
    }

    @Override
    public final boolean j() {
        return this.a.j();
    }

    @Override
    public final int n(long j) {
        return this.a.n(j - this.b);
    }

    @Override
    public final int r(bq4 bq4Var, zb3 zb3Var, int i) {
        int r = this.a.r(bq4Var, zb3Var, i);
        if (r == -4) {
            zb3Var.e += this.b;
        }
        return r;
    }
}
