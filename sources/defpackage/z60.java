package defpackage;
public final class z60 implements m08 {
    public static final z60 a = new Object();
    public static final pe4 b = pe4.c("arch");
    public static final pe4 c = pe4.c("libraryName");
    public static final pe4 d = pe4.c("buildId");

    @Override
    public final void a(Object obj, Object obj2) {
        p13 p13Var = (p13) obj;
        n08 n08Var = (n08) obj2;
        n08Var.a(b, ((p90) p13Var).a);
        p90 p90Var = (p90) p13Var;
        n08Var.a(c, p90Var.b);
        n08Var.a(d, p90Var.c);
    }
}
