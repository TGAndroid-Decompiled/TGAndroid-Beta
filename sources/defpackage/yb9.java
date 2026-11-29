package defpackage;
public final class yb9 {
    public kc9 a;
    public kc9 b;
    public y96 c;
    public da4[] d;
    public boolean e;
    public short f;

    public final do4 a() {
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (this.a != null) {
            z = true;
        } else {
            z = false;
        }
        hze.a("Must set register function", z);
        if (this.b != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        hze.a("Must set unregister function", z2);
        if (this.c != null) {
            z3 = true;
        }
        hze.a("Must set holder", z3);
        w96 w96Var = this.c.b;
        hze.i(w96Var, "Key must not be null");
        return new do4(new had(this, this.c, this.d, this.e, this.f), new ufb(this, w96Var, (byte) 9), (byte) 22);
    }
}
