package defpackage;
public final class w60 implements fz7 {
    public static final w60 a = new Object();
    public static final re4 b = re4.c("eventTimeMs");
    public static final re4 c = re4.c("eventCode");
    public static final re4 d = re4.c("complianceData");
    public static final re4 e = re4.c("eventUptimeMs");
    public static final re4 f = re4.c("sourceExtension");
    public static final re4 g = re4.c("sourceExtensionJsonProto3");
    public static final re4 h = re4.c("timezoneOffsetSeconds");
    public static final re4 i = re4.c("networkConnectionInfo");
    public static final re4 j = re4.c("experimentIds");

    @Override
    public final void a(Object obj, Object obj2) {
        uk6 uk6Var = (uk6) obj;
        gz7 gz7Var = (gz7) obj2;
        gz7Var.g(b, ((lb0) uk6Var).a);
        lb0 lb0Var = (lb0) uk6Var;
        gz7Var.a(c, lb0Var.b);
        gz7Var.a(d, lb0Var.c);
        gz7Var.g(e, lb0Var.d);
        gz7Var.a(f, lb0Var.e);
        gz7Var.a(g, lb0Var.f);
        gz7Var.g(h, lb0Var.g);
        gz7Var.a(i, lb0Var.h);
        gz7Var.a(j, lb0Var.i);
    }
}
