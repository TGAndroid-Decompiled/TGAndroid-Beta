package defpackage;
public final class vzb implements ky4 {
    public static final vzb a;
    private static final gga descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        lo8 lo8Var = new lo8("com.google.firebase.sessions.Time", obj, 3);
        lo8Var.j("ms", false);
        lo8Var.j("us", true);
        lo8Var.j("seconds", true);
        descriptor = lo8Var;
    }

    @Override
    public final v26[] a() {
        un6 un6Var = un6.a;
        return new v26[]{un6Var, un6Var, un6Var};
    }

    @Override
    public final void b(k40 k40Var, Object obj) {
        xzb xzbVar = (xzb) obj;
        xzbVar.getClass();
        gga ggaVar = descriptor;
        k40 a2 = k40Var.a(ggaVar);
        long j = xzbVar.a;
        long j2 = xzbVar.c;
        long j3 = xzbVar.b;
        a2.f(ggaVar, 0, j);
        if (a2.p(ggaVar) || j3 != j * 1000) {
            a2.f(ggaVar, 1, j3);
        }
        if (a2.p(ggaVar) || j2 != j / 1000) {
            a2.f(ggaVar, 2, j2);
        }
        a2.l(ggaVar);
    }

    @Override
    public final Object c(vtf vtfVar) {
        gga ggaVar = descriptor;
        vtf b = vtfVar.b(ggaVar);
        int i = 0;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        boolean z = true;
        while (z) {
            int c = b.c(ggaVar);
            if (c != -1) {
                if (c != 0) {
                    if (c != 1) {
                        if (c == 2) {
                            j3 = b.g(ggaVar, 2);
                            i |= 4;
                        } else {
                            throw new m26(c);
                        }
                    } else {
                        j2 = b.g(ggaVar, 1);
                        i |= 2;
                    }
                } else {
                    j = b.g(ggaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        b.o(ggaVar);
        return new xzb(i, j, j2, j3);
    }

    @Override
    public final gga d() {
        return descriptor;
    }
}
