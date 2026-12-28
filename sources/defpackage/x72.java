package defpackage;
public final class x72 extends hl8 {
    public boolean a;
    public final int b;
    public final o82 c;

    public x72(o82 o82Var, int i) {
        this.c = o82Var;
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
