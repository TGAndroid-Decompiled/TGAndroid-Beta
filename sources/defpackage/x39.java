package defpackage;
public final class x39 implements e35 {
    public static final x39 a;
    private static final opa descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        iw8 iw8Var = new iw8("com.google.firebase.sessions.ProcessData", obj, 2);
        iw8Var.j("pid", false);
        iw8Var.j("uuid", false);
        descriptor = iw8Var;
    }

    @Override
    public final a96[] a() {
        return new a96[]{y26.a, zub.a};
    }

    @Override
    public final void b(u40 u40Var, Object obj) {
        z39 z39Var = (z39) obj;
        z39Var.getClass();
        opa opaVar = descriptor;
        u40 a2 = u40Var.a(opaVar);
        int i = z39Var.a;
        a2.c(opaVar, 0);
        a2.d(i);
        String str = z39Var.b;
        str.getClass();
        a2.c(opaVar, 1);
        a2.k(str);
        a2.l(opaVar);
    }

    @Override
    public final Object c(i6g i6gVar) {
        opa opaVar = descriptor;
        i6g a2 = i6gVar.a(opaVar);
        String str = null;
        boolean z = true;
        int i = 0;
        int i2 = 0;
        while (z) {
            int b = a2.b(opaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b == 1) {
                        str = a2.n(opaVar, 1);
                        i |= 2;
                    } else {
                        throw new r86(b);
                    }
                } else {
                    i2 = a2.f(opaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(opaVar);
        return new z39(i, i2, str);
    }

    @Override
    public final opa d() {
        return descriptor;
    }
}
