package defpackage;
public final class xra implements d45 {
    public static final xra a;
    private static final xqa descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        qx8 qx8Var = new qx8("com.google.firebase.sessions.settings.SessionConfigs", obj, 5);
        qx8Var.j("sessionsEnabled", false);
        qx8Var.j("sessionSamplingRate", false);
        qx8Var.j("sessionTimeoutSeconds", false);
        qx8Var.j("cacheDurationSeconds", false);
        qx8Var.j("cacheUpdatedTimeSeconds", false);
        descriptor = qx8Var;
    }

    @Override
    public final aa6[] a() {
        aa6 a2 = o2g.a(dp0.a);
        aa6 a3 = o2g.a(mw3.a);
        x36 x36Var = x36.a;
        return new aa6[]{a2, a3, o2g.a(x36Var), o2g.a(x36Var), o2g.a(ev6.a)};
    }

    @Override
    public final void b(s50 s50Var, Object obj) {
        zra zraVar = (zra) obj;
        zraVar.getClass();
        xqa xqaVar = descriptor;
        s50 a2 = s50Var.a(xqaVar);
        a2.h(xqaVar, 0, dp0.a, zraVar.a);
        a2.h(xqaVar, 1, mw3.a, zraVar.b);
        x36 x36Var = x36.a;
        a2.h(xqaVar, 2, x36Var, zraVar.c);
        a2.h(xqaVar, 3, x36Var, zraVar.d);
        a2.h(xqaVar, 4, ev6.a, zraVar.e);
        a2.l(xqaVar);
    }

    @Override
    public final Object c(bsh bshVar) {
        xqa xqaVar = descriptor;
        bsh b = bshVar.b(xqaVar);
        int i = 0;
        Boolean bool = null;
        Double d = null;
        Integer num = null;
        Integer num2 = null;
        Long l = null;
        boolean z = true;
        while (z) {
            int c = b.c(xqaVar);
            if (c != -1) {
                if (c != 0) {
                    if (c != 1) {
                        if (c != 2) {
                            if (c != 3) {
                                if (c == 4) {
                                    l = (Long) b.j(xqaVar, 4, ev6.a, l);
                                    i |= 16;
                                } else {
                                    throw new r96(c);
                                }
                            } else {
                                num2 = (Integer) b.j(xqaVar, 3, x36.a, num2);
                                i |= 8;
                            }
                        } else {
                            num = (Integer) b.j(xqaVar, 2, x36.a, num);
                            i |= 4;
                        }
                    } else {
                        d = (Double) b.j(xqaVar, 1, mw3.a, d);
                        i |= 2;
                    }
                } else {
                    bool = (Boolean) b.j(xqaVar, 0, dp0.a, bool);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        b.o(xqaVar);
        return new zra(i, bool, d, num, num2, l);
    }

    @Override
    public final xqa d() {
        return descriptor;
    }
}
