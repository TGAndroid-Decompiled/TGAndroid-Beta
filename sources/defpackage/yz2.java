package defpackage;
public final class yz2 {
    public final xz2 a;
    public long b;
    public boolean c;
    public final wa2 d = new wa2(this, (byte) 21);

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
        wa2 wa2Var = this.d;
        nm.r(wa2Var);
        nm.i3(wa2Var, 1000L);
    }

    public final void b() {
        this.c = false;
        nm.r(this.d);
    }
}
