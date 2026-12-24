package defpackage;
public final class wq9 {
    public ir9 a;
    public ir9 b;
    public gl6 c;
    public pg4[] d;
    public boolean e;
    public short f;

    public final ct4 a() {
        boolean z;
        boolean z2;
        boolean z3 = true;
        if (this.a != null) {
            z = true;
        } else {
            z = false;
        }
        zkf.a("Must set register function", z);
        if (this.b != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        zkf.a("Must set unregister function", z2);
        if (this.c == null) {
            z3 = false;
        }
        zkf.a("Must set holder", z3);
        el6 el6Var = this.c.b;
        zkf.i(el6Var, "Key must not be null");
        return new ct4(new bvd(this, this.c, this.d, this.e, this.f), new e6b(this, el6Var, false, (byte) 11), (byte) 24);
    }
}
