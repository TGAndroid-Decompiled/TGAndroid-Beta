package defpackage;
public final class wz2 {
    public final vz2 a;
    public long b;
    public boolean c;
    public final va2 d = new va2(this, (byte) 21);

    public wz2(vz2 vz2Var) {
        this.a = vz2Var;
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
        va2 va2Var = this.d;
        nm.r(va2Var);
        nm.i3(va2Var, 1000L);
    }

    public final void b() {
        this.c = false;
        nm.r(this.d);
    }
}
