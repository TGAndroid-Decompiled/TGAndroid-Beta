package defpackage;
public final class zt5 extends v2 {
    public final bu5 d;

    public zt5(bu5 bu5Var, int i) {
        super(bu5Var.size(), i);
        this.d = bu5Var;
    }

    @Override
    public final Object a(int i) {
        return this.d.get(i);
    }
}
