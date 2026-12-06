package defpackage;
public final class ws5 extends v2 {
    public final ys5 d;

    public ws5(ys5 ys5Var, int i) {
        super(ys5Var.size(), i);
        this.d = ys5Var;
    }

    @Override
    public final Object a(int i) {
        return this.d.get(i);
    }
}
