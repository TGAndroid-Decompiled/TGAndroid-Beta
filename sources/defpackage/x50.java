package defpackage;
public final class x50 implements dv7 {
    public static final x50 a = new Object();
    public static final pc4 b = pc4.c("eventTimeMs");
    public static final pc4 c = pc4.c("eventCode");
    public static final pc4 d = pc4.c("complianceData");
    public static final pc4 e = pc4.c("eventUptimeMs");
    public static final pc4 f = pc4.c("sourceExtension");
    public static final pc4 g = pc4.c("sourceExtensionJsonProto3");
    public static final pc4 h = pc4.c("timezoneOffsetSeconds");
    public static final pc4 i = pc4.c("networkConnectionInfo");
    public static final pc4 j = pc4.c("experimentIds");

    @Override
    public final void a(Object obj, Object obj2) {
        hh6 hh6Var = (hh6) obj;
        ev7 ev7Var = (ev7) obj2;
        ev7Var.g(b, ((ma0) hh6Var).a);
        ma0 ma0Var = (ma0) hh6Var;
        ev7Var.a(c, ma0Var.b);
        ev7Var.a(d, ma0Var.c);
        ev7Var.g(e, ma0Var.d);
        ev7Var.a(f, ma0Var.e);
        ev7Var.a(g, ma0Var.f);
        ev7Var.g(h, ma0Var.g);
        ev7Var.a(i, ma0Var.h);
        ev7Var.a(j, ma0Var.i);
    }
}
