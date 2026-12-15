package defpackage;
public final class x80 implements gz7 {
    public static final x80 a = new Object();
    public static final se4 b = se4.c("rolloutId");
    public static final se4 c = se4.c("parameterKey");
    public static final se4 d = se4.c("parameterValue");
    public static final se4 e = se4.c("variantId");
    public static final se4 f = se4.c("templateVersion");

    @Override
    public final void a(Object obj, Object obj2) {
        yv9 yv9Var = (yv9) obj;
        hz7 hz7Var = (hz7) obj2;
        hz7Var.a(b, ((tb0) yv9Var).b);
        tb0 tb0Var = (tb0) yv9Var;
        hz7Var.a(c, tb0Var.c);
        hz7Var.a(d, tb0Var.d);
        hz7Var.a(e, tb0Var.e);
        hz7Var.g(f, tb0Var.f);
    }
}
