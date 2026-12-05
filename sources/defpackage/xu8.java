package defpackage;
public final class xu8 implements cy4 {
    public static final xu8 a;
    private static final ifa descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        hn8 hn8Var = new hn8("com.google.firebase.sessions.ProcessData", obj, 2);
        hn8Var.j("pid", false);
        hn8Var.j("uuid", false);
        descriptor = hn8Var;
    }

    @Override
    public final n16[] a() {
        return new n16[]{nv5.a, kkb.a};
    }

    @Override
    public final void b(a40 a40Var, Object obj) {
        zu8 zu8Var = (zu8) obj;
        zu8Var.getClass();
        ifa ifaVar = descriptor;
        a40 a2 = a40Var.a(ifaVar);
        int i = zu8Var.a;
        a2.c(ifaVar, 0);
        a2.d(i);
        String str = zu8Var.b;
        str.getClass();
        a2.c(ifaVar, 1);
        a2.k(str);
        a2.l(ifaVar);
    }

    @Override
    public final Object c(etf etfVar) {
        ifa ifaVar = descriptor;
        etf a2 = etfVar.a(ifaVar);
        String str = null;
        boolean z = true;
        int i = 0;
        int i2 = 0;
        while (z) {
            int b = a2.b(ifaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b == 1) {
                        str = a2.n(ifaVar, 1);
                        i |= 2;
                    } else {
                        throw new e16(b);
                    }
                } else {
                    i2 = a2.f(ifaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(ifaVar);
        return new zu8(i, i2, str);
    }

    @Override
    public final ifa d() {
        return descriptor;
    }
}
