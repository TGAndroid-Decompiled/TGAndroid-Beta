package defpackage;
public final class x27 implements f37 {
    public final byte a;
    public final f37 b;

    public x27(f37 f37Var, byte b) {
        this.a = b;
        this.b = f37Var;
    }

    @Override
    public final Object m(n17 n17Var, l07 l07Var, int i) {
        byte b = this.a;
        f37 f37Var = this.b;
        switch (b) {
            case 0:
                if (n17Var == null) {
                    i37.e(null, l07Var, i, f37Var, new qi(l07Var, i, (byte) 14));
                    throw null;
                }
                throw new ClassCastException();
            default:
                return i37.e(n17Var, l07Var, i, f37Var, new ug(n17Var, l07Var, i, (byte) 9));
        }
    }
}
