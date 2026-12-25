package defpackage;
public final class zv4 extends u2 {
    public final byte d = 0;
    public final Iterable e;

    public zv4(x06 x06Var, int i) {
        super(x06Var.size(), i);
        this.e = x06Var;
    }

    @Override
    public final Object a(int i) {
        byte b = this.d;
        Iterable iterable = this.e;
        switch (b) {
            case 0:
                return ((aw4) iterable).a[i].iterator();
            default:
                return ((x06) iterable).get(i);
        }
    }

    public zv4(aw4 aw4Var, int i) {
        super(i, 0);
        this.e = aw4Var;
    }
}
