package defpackage;
public final class vv4 extends u2 {
    public final byte d = 1;
    public final Iterable e;

    public vv4(t06 t06Var, int i) {
        super(t06Var.size(), i);
        this.e = t06Var;
    }

    @Override
    public final Object a(int i) {
        byte b = this.d;
        Iterable iterable = this.e;
        switch (b) {
            case 0:
                return ((wv4) iterable).a[i].iterator();
            default:
                return ((t06) iterable).get(i);
        }
    }

    public vv4(wv4 wv4Var, int i) {
        super(i, 0);
        this.e = wv4Var;
    }
}
