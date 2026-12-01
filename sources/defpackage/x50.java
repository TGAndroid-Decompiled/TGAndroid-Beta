package defpackage;
public final class x50 implements gv7 {
    public static final x50 a = new Object();
    public static final qc4 b = qc4.c("eventTimeMs");
    public static final qc4 c = qc4.c("eventCode");
    public static final qc4 d = qc4.c("complianceData");
    public static final qc4 e = qc4.c("eventUptimeMs");
    public static final qc4 f = qc4.c("sourceExtension");
    public static final qc4 g = qc4.c("sourceExtensionJsonProto3");
    public static final qc4 h = qc4.c("timezoneOffsetSeconds");
    public static final qc4 i = qc4.c("networkConnectionInfo");
    public static final qc4 j = qc4.c("experimentIds");

    @Override
    public final void a(Object obj, Object obj2) {
        ih6 ih6Var = (ih6) obj;
        hv7 hv7Var = (hv7) obj2;
        hv7Var.g(b, ((ma0) ih6Var).a);
        ma0 ma0Var = (ma0) ih6Var;
        hv7Var.a(c, ma0Var.b);
        hv7Var.a(d, ma0Var.c);
        hv7Var.g(e, ma0Var.d);
        hv7Var.a(f, ma0Var.e);
        hv7Var.a(g, ma0Var.f);
        hv7Var.g(h, ma0Var.g);
        hv7Var.a(i, ma0Var.h);
        hv7Var.a(j, ma0Var.i);
    }
}
