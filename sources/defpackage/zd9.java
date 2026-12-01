package defpackage;
public final class zd9 {
    public le9 a;
    public le9 b;
    public eb6 c;
    public ha4[] d;
    public boolean e;
    public short f;

    public final ap4 a() {
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (this.a != null) {
            z = true;
        } else {
            z = false;
        }
        w1f.a("Must set register function", z);
        if (this.b != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        w1f.a("Must set unregister function", z2);
        if (this.c != null) {
            z3 = true;
        }
        w1f.a("Must set holder", z3);
        cb6 cb6Var = this.c.b;
        w1f.i(cb6Var, "Key must not be null");
        return new ap4(new qcd(this, this.c, this.d, this.e, this.f), new whb(this, cb6Var, (byte) 9), (byte) 22);
    }
}
