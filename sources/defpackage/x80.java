package defpackage;
public final class x80 implements y68 {
    public static final x80 a = new Object();
    public static final jj4 b = jj4.c("baseAddress");
    public static final jj4 c = jj4.c("size");
    public static final jj4 d = jj4.c("name");
    public static final jj4 e = jj4.c("uuid");

    @Override
    public final void a(Object obj, Object obj2) {
        byte[] bArr;
        j43 j43Var = (j43) obj;
        z68 z68Var = (z68) obj2;
        z68Var.g(b, ((rb0) j43Var).a);
        rb0 rb0Var = (rb0) j43Var;
        z68Var.g(c, rb0Var.b);
        z68Var.a(d, rb0Var.c);
        String str = rb0Var.d;
        if (str != null) {
            bArr = str.getBytes(a53.a);
        } else {
            bArr = null;
        }
        z68Var.a(e, bArr);
    }
}
