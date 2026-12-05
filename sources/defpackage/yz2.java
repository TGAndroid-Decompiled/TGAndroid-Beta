package defpackage;
public final class yz2 {
    public final xz2 a;
    public long b;
    public boolean c;
    public final be2 d = new be2(this, (byte) 19);

    public yz2(xz2 xz2Var) {
        this.a = xz2Var;
    }

    public final void a(long j) {
        if (this.c && this.b == j) {
            return;
        }
        this.b = j;
        if (j <= 0) {
            b();
            return;
        }
        this.c = true;
        be2 be2Var = this.d;
        pl.r(be2Var);
        pl.f3(be2Var, 1000L);
    }

    public final void b() {
        this.c = false;
        pl.r(this.d);
    }
}
