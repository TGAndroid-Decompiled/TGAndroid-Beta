package defpackage;
public final class zyb implements cy4 {
    public static final zyb a;
    private static final ifa descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        hn8 hn8Var = new hn8("com.google.firebase.sessions.Time", obj, 3);
        hn8Var.j("ms", false);
        hn8Var.j("us", true);
        hn8Var.j("seconds", true);
        descriptor = hn8Var;
    }

    @Override
    public final n16[] a() {
        km6 km6Var = km6.a;
        return new n16[]{km6Var, km6Var, km6Var};
    }

    @Override
    public final void b(a40 a40Var, Object obj) {
        bzb bzbVar = (bzb) obj;
        bzbVar.getClass();
        ifa ifaVar = descriptor;
        a40 a2 = a40Var.a(ifaVar);
        long j = bzbVar.a;
        long j2 = bzbVar.c;
        long j3 = bzbVar.b;
        a2.f(ifaVar, 0, j);
        if (a2.p(ifaVar) || j3 != j * 1000) {
            a2.f(ifaVar, 1, j3);
        }
        if (a2.p(ifaVar) || j2 != j / 1000) {
            a2.f(ifaVar, 2, j2);
        }
        a2.l(ifaVar);
    }

    @Override
    public final Object c(etf etfVar) {
        ifa ifaVar = descriptor;
        etf a2 = etfVar.a(ifaVar);
        int i = 0;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        boolean z = true;
        while (z) {
            int b = a2.b(ifaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b != 1) {
                        if (b == 2) {
                            j3 = a2.h(ifaVar, 2);
                            i |= 4;
                        } else {
                            throw new e16(b);
                        }
                    } else {
                        j2 = a2.h(ifaVar, 1);
                        i |= 2;
                    }
                } else {
                    j = a2.h(ifaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(ifaVar);
        return new bzb(i, j, j2, j3);
    }

    @Override
    public final ifa d() {
        return descriptor;
    }
}
