package defpackage;
public final class zv8 implements ky4 {
    public static final zv8 a;
    private static final gga descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        lo8 lo8Var = new lo8("com.google.firebase.sessions.ProcessData", obj, 2);
        lo8Var.j("pid", false);
        lo8Var.j("uuid", false);
        descriptor = lo8Var;
    }

    @Override
    public final v26[] a() {
        return new v26[]{uw5.a, jlb.a};
    }

    @Override
    public final void b(k40 k40Var, Object obj) {
        bw8 bw8Var = (bw8) obj;
        bw8Var.getClass();
        gga ggaVar = descriptor;
        k40 a2 = k40Var.a(ggaVar);
        int i = bw8Var.a;
        a2.c(ggaVar, 0);
        a2.d(i);
        String str = bw8Var.b;
        str.getClass();
        a2.c(ggaVar, 1);
        a2.k(str);
        a2.l(ggaVar);
    }

    @Override
    public final Object c(vtf vtfVar) {
        gga ggaVar = descriptor;
        vtf b = vtfVar.b(ggaVar);
        String str = null;
        boolean z = true;
        int i = 0;
        int i2 = 0;
        while (z) {
            int c = b.c(ggaVar);
            if (c != -1) {
                if (c != 0) {
                    if (c == 1) {
                        str = b.n(ggaVar, 1);
                        i |= 2;
                    } else {
                        throw new m26(c);
                    }
                } else {
                    i2 = b.e(ggaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        b.o(ggaVar);
        return new bw8(i, i2, str);
    }

    @Override
    public final gga d() {
        return descriptor;
    }
}
