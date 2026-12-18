package defpackage;
public final class x70 implements j58 {
    public static final x70 a = new Object();
    public static final fi4 b = fi4.c("baseAddress");
    public static final fi4 c = fi4.c("size");
    public static final fi4 d = fi4.c("name");
    public static final fi4 e = fi4.c("uuid");

    @Override
    public final void a(Object obj, Object obj2) {
        byte[] bArr;
        g33 g33Var = (g33) obj;
        k58 k58Var = (k58) obj2;
        k58Var.g(b, ((ra0) g33Var).a);
        ra0 ra0Var = (ra0) g33Var;
        k58Var.g(c, ra0Var.b);
        k58Var.a(d, ra0Var.c);
        String str = ra0Var.d;
        if (str != null) {
            bArr = str.getBytes(x33.a);
        } else {
            bArr = null;
        }
        k58Var.a(e, bArr);
    }
}
