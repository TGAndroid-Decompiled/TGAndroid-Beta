package defpackage;
public final class x92 extends st8 {
    public boolean a;
    public final int b;
    public final oa2 c;

    public x92(oa2 oa2Var, int i) {
        this.c = oa2Var;
        this.b = i;
    }

    @Override
    public final void C() {
        if (this.a) {
            this.c.s0(this.b);
        }
    }

    @Override
    public final void I() {
        this.c.w0(this.b, null);
    }

    @Override
    public final void W() {
        this.a = true;
    }

    @Override
    public final boolean y() {
        return false;
    }
}
