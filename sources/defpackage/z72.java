package defpackage;
public final class z72 extends bi8 {
    public boolean a;
    public final int b;
    public final p82 c;

    public z72(p82 p82Var, int i) {
        this.c = p82Var;
        this.b = i;
    }

    @Override
    public final void C() {
        if (this.a) {
            this.c.r0(this.b);
        }
    }

    @Override
    public final void I() {
        this.c.v0(this.b, null);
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
