package defpackage;
public final class zu5 extends v2 {
    public final bv5 d;

    public zu5(bv5 bv5Var, int i) {
        super(bv5Var.size(), i);
        this.d = bv5Var;
    }

    @Override
    public final Object a(int i) {
        return this.d.get(i);
    }
}
