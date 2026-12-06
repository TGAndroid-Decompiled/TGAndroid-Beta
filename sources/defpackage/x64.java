package defpackage;
public enum x64 {
    L(1),
    M(0),
    Q(3),
    H(2);
    
    public static final x64[] e;
    public final byte a;

    static {
        x64 x64Var;
        x64 x64Var2 = L;
        e = new x64[]{M, x64Var2, H, x64Var};
    }

    x64(int i) {
        this.a = i;
    }
}
