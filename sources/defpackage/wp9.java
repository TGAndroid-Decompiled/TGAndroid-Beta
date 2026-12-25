package defpackage;
public final class wp9 {
    public iq9 a;
    public iq9 b;
    public el6 c;
    public ng4[] d;
    public boolean e;
    public short f;

    public final at4 a() {
        boolean z;
        boolean z2;
        boolean z3 = true;
        if (this.a != null) {
            z = true;
        } else {
            z = false;
        }
        rjf.a("Must set register function", z);
        if (this.b != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        rjf.a("Must set unregister function", z2);
        if (this.c == null) {
            z3 = false;
        }
        rjf.a("Must set holder", z3);
        cl6 cl6Var = this.c.b;
        rjf.i(cl6Var, "Key must not be null");
        return new at4(new std(this, this.c, this.d, this.e, this.f), new f5b(this, cl6Var, false, (byte) 11), (byte) 24);
    }
}
