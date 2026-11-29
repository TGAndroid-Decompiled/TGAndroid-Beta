package defpackage;
public final class y60 implements et7 {
    public static final y60 a = new Object();
    public static final vb4 b = vb4.c("identifier");
    public static final vb4 c = vb4.c("version");
    public static final vb4 d = vb4.c("displayVersion");
    public static final vb4 e = vb4.c("organization");
    public static final vb4 f = vb4.c("installationUuid");
    public static final vb4 g = vb4.c("developmentPlatform");
    public static final vb4 h = vb4.c("developmentPlatformVersion");

    @Override
    public final void a(Object obj, Object obj2) {
        o03 o03Var = (o03) obj;
        ft7 ft7Var = (ft7) obj2;
        ft7Var.a(b, ((o90) o03Var).a);
        o90 o90Var = (o90) o03Var;
        ft7Var.a(c, o90Var.b);
        ft7Var.a(d, o90Var.c);
        ft7Var.a(e, null);
        ft7Var.a(f, o90Var.d);
        ft7Var.a(g, o90Var.e);
        ft7Var.a(h, o90Var.f);
    }
}
