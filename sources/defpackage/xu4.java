package defpackage;
public final class xu4 extends u2 {
    public final byte d = 1;
    public final Iterable e;

    public xu4(uz5 uz5Var, int i) {
        super(uz5Var.size(), i);
        this.e = uz5Var;
    }

    @Override
    public final Object a(int i) {
        byte b = this.d;
        Iterable iterable = this.e;
        switch (b) {
            case 0:
                return ((yu4) iterable).a[i].iterator();
            default:
                return ((uz5) iterable).get(i);
        }
    }

    public xu4(yu4 yu4Var, int i) {
        super(i, 0);
        this.e = yu4Var;
    }
}
