package defpackage;
public final class wu5 extends v2 {
    public final yu5 d;

    public wu5(yu5 yu5Var, int i) {
        super(yu5Var.size(), i);
        this.d = yu5Var;
    }

    @Override
    public final Object a(int i) {
        return this.d.get(i);
    }
}
