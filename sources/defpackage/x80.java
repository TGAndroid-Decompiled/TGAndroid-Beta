package defpackage;
public final class x80 implements k68 {
    public static final x80 a = new Object();
    public static final hj4 b = hj4.c("baseAddress");
    public static final hj4 c = hj4.c("size");
    public static final hj4 d = hj4.c("name");
    public static final hj4 e = hj4.c("uuid");

    @Override
    public final void a(Object obj, Object obj2) {
        byte[] bArr;
        h43 h43Var = (h43) obj;
        l68 l68Var = (l68) obj2;
        l68Var.g(b, ((rb0) h43Var).a);
        rb0 rb0Var = (rb0) h43Var;
        l68Var.g(c, rb0Var.b);
        l68Var.a(d, rb0Var.c);
        String str = rb0Var.d;
        if (str != null) {
            bArr = str.getBytes(y43.a);
        } else {
            bArr = null;
        }
        l68Var.a(e, bArr);
    }
}
