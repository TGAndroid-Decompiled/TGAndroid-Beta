package defpackage;
public final class wea implements tx4 {
    public static final wea a;
    private static final bea descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        am8 am8Var = new am8("com.google.firebase.sessions.settings.SessionConfigs", obj, 5);
        am8Var.j("sessionsEnabled", false);
        am8Var.j("sessionSamplingRate", false);
        am8Var.j("sessionTimeoutSeconds", false);
        am8Var.j("cacheDurationSeconds", false);
        am8Var.j("cacheUpdatedTimeSeconds", false);
        descriptor = am8Var;
    }

    @Override
    public final d16[] a() {
        d16 a2 = l1e.a(en0.a);
        d16 a3 = l1e.a(wr3.a);
        ev5 ev5Var = ev5.a;
        return new d16[]{a2, a3, l1e.a(ev5Var), l1e.a(ev5Var), l1e.a(zl6.a)};
    }

    @Override
    public final void b(z30 z30Var, Object obj) {
        yea yeaVar = (yea) obj;
        yeaVar.getClass();
        bea beaVar = descriptor;
        z30 a2 = z30Var.a(beaVar);
        a2.h(beaVar, 0, en0.a, yeaVar.a);
        a2.h(beaVar, 1, wr3.a, yeaVar.b);
        ev5 ev5Var = ev5.a;
        a2.h(beaVar, 2, ev5Var, yeaVar.c);
        a2.h(beaVar, 3, ev5Var, yeaVar.d);
        a2.h(beaVar, 4, zl6.a, yeaVar.e);
        a2.l(beaVar);
    }

    @Override
    public final Object c(qrf qrfVar) {
        bea beaVar = descriptor;
        qrf a2 = qrfVar.a(beaVar);
        int i = 0;
        Boolean bool = null;
        Double d = null;
        Integer num = null;
        Integer num2 = null;
        Long l = null;
        boolean z = true;
        while (z) {
            int b = a2.b(beaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b != 1) {
                        if (b != 2) {
                            if (b != 3) {
                                if (b == 4) {
                                    l = (Long) a2.j(beaVar, 4, zl6.a, l);
                                    i |= 16;
                                } else {
                                    throw new u06(b);
                                }
                            } else {
                                num2 = (Integer) a2.j(beaVar, 3, ev5.a, num2);
                                i |= 8;
                            }
                        } else {
                            num = (Integer) a2.j(beaVar, 2, ev5.a, num);
                            i |= 4;
                        }
                    } else {
                        d = (Double) a2.j(beaVar, 1, wr3.a, d);
                        i |= 2;
                    }
                } else {
                    bool = (Boolean) a2.j(beaVar, 0, en0.a, bool);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(beaVar);
        return new yea(i, bool, d, num, num2, l);
    }

    @Override
    public final bea d() {
        return descriptor;
    }
}
