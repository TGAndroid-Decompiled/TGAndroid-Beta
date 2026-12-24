package defpackage;
public final class z72 extends kn8 {
    public boolean a;
    public final int b;
    public final q82 c;

    public z72(q82 q82Var, int i) {
        this.c = q82Var;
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
