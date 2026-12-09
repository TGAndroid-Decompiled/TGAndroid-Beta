package defpackage;
public final class z47 implements h57 {
    public final byte a;
    public final h57 b;

    public z47(h57 h57Var, byte b) {
        this.a = b;
        this.b = h57Var;
    }

    @Override
    public final Object n(q37 q37Var, p27 p27Var, int i) {
        byte b = this.a;
        h57 h57Var = this.b;
        switch (b) {
            case 0:
                if (q37Var == null) {
                    k57.e(null, p27Var, i, h57Var, new qh(p27Var, i, (byte) 14));
                    throw null;
                }
                throw new ClassCastException();
            default:
                return k57.e(q37Var, p27Var, i, h57Var, new wf(q37Var, p27Var, i, (byte) 9));
        }
    }
}
