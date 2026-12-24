package defpackage;
public final class w08 extends di6 {
    public final int I;
    public final x08 J;

    public w08(x08 x08Var, int i) {
        super(1, false);
        this.J = x08Var;
        this.I = i;
    }

    @Override
    public final boolean e() {
        if (!this.J.F3.b1(this.I) && super.e()) {
            return true;
        }
        return false;
    }
}
