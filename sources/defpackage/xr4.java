package defpackage;
public final class xr4 extends u2 {
    public final byte d = 1;
    public final Iterable e;

    public xr4(dv5 dv5Var, int i) {
        super(dv5Var.size(), i);
        this.e = dv5Var;
    }

    @Override
    public final Object a(int i) {
        byte b = this.d;
        Iterable iterable = this.e;
        switch (b) {
            case 0:
                return ((yr4) iterable).a[i].iterator();
            default:
                return ((dv5) iterable).get(i);
        }
    }

    public xr4(yr4 yr4Var, int i) {
        super(i, 0);
        this.e = yr4Var;
    }
}
