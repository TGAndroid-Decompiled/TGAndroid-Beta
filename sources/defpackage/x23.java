package defpackage;
public final class x23 {
    public final w23 a;
    public long b;
    public boolean c;
    public final dd2 d = new dd2(this, (byte) 21);

    public x23(w23 w23Var) {
        this.a = w23Var;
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
        dd2 dd2Var = this.d;
        cn.r(dd2Var);
        cn.h3(dd2Var, 1000L);
    }

    public final void b() {
        this.c = false;
        cn.r(this.d);
    }
}
