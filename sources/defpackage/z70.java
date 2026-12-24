package defpackage;
public final class z70 implements m08 {
    public static final z70 a = new Object();
    public static final pe4 b = pe4.c("platform");
    public static final pe4 c = pe4.c("version");
    public static final pe4 d = pe4.c("buildVersion");
    public static final pe4 e = pe4.c("jailbroken");

    @Override
    public final void a(Object obj, Object obj2) {
        n23 n23Var = (n23) obj;
        n08 n08Var = (n08) obj2;
        n08Var.e(b, ((va0) n23Var).a);
        va0 va0Var = (va0) n23Var;
        n08Var.a(c, va0Var.b);
        n08Var.a(d, va0Var.c);
        n08Var.d(e, va0Var.d);
    }
}
