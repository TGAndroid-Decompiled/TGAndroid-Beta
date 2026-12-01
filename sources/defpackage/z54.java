package defpackage;
public enum z54 {
    L(1),
    M(0),
    Q(3),
    H(2);
    
    public static final z54[] e;
    public final byte a;

    static {
        z54 z54Var;
        z54 z54Var2 = L;
        e = new z54[]{M, z54Var2, H, z54Var};
    }

    z54(int i) {
        this.a = i;
    }
}
