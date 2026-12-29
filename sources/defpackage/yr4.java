package defpackage;
public final class yr4 extends u2 {
    public final byte d = 1;
    public final Iterable e;

    public yr4(fv5 fv5Var, int i) {
        super(fv5Var.size(), i);
        this.e = fv5Var;
    }

    @Override
    public final Object a(int i) {
        byte b = this.d;
        Iterable iterable = this.e;
        switch (b) {
            case 0:
                return ((zr4) iterable).a[i].iterator();
            default:
                return ((fv5) iterable).get(i);
        }
    }

    public yr4(zr4 zr4Var, int i) {
        super(i, 0);
        this.e = zr4Var;
    }
}
