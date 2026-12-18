package defpackage;
public final class x13 {
    public final w13 a;
    public long b;
    public boolean c;
    public final og2 d = new og2(this, (byte) 18);

    public x13(w13 w13Var) {
        this.a = w13Var;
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
        og2 og2Var = this.d;
        cm.r(og2Var);
        cm.g3(og2Var, 1000L);
    }

    public final void b() {
        this.c = false;
        cm.r(this.d);
    }
}
