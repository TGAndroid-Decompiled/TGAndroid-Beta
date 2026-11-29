package defpackage;
public enum w54 {
    L(1),
    M(0),
    Q(3),
    H(2);
    
    public static final w54[] e;
    public final byte a;

    static {
        w54 w54Var;
        w54 w54Var2 = L;
        e = new w54[]{M, w54Var2, H, w54Var};
    }

    w54(int i) {
        this.a = i;
    }
}
