package defpackage;
public final class xu5 extends v2 {
    public final zu5 d;

    public xu5(zu5 zu5Var, int i) {
        super(zu5Var.size(), i);
        this.d = zu5Var;
    }

    @Override
    public final Object a(int i) {
        return this.d.get(i);
    }
}
