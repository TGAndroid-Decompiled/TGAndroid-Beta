package defpackage;
public final class yw8 implements yy4 {
    public static final yw8 a;
    private static final lha descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        lp8 lp8Var = new lp8("com.google.firebase.sessions.ProcessData", obj, 2);
        lp8Var.j("pid", false);
        lp8Var.j("uuid", false);
        descriptor = lp8Var;
    }

    @Override
    public final r36[] a() {
        return new r36[]{qx5.a, vmb.a};
    }

    @Override
    public final void b(k40 k40Var, Object obj) {
        ax8 ax8Var = (ax8) obj;
        ax8Var.getClass();
        lha lhaVar = descriptor;
        k40 a2 = k40Var.a(lhaVar);
        int i = ax8Var.a;
        a2.c(lhaVar, 0);
        a2.d(i);
        String str = ax8Var.b;
        str.getClass();
        a2.c(lhaVar, 1);
        a2.k(str);
        a2.l(lhaVar);
    }

    @Override
    public final Object c(ovf ovfVar) {
        lha lhaVar = descriptor;
        ovf a2 = ovfVar.a(lhaVar);
        String str = null;
        boolean z = true;
        int i = 0;
        int i2 = 0;
        while (z) {
            int b = a2.b(lhaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b == 1) {
                        str = a2.n(lhaVar, 1);
                        i |= 2;
                    } else {
                        throw new i36(b);
                    }
                } else {
                    i2 = a2.f(lhaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(lhaVar);
        return new ax8(i, i2, str);
    }

    @Override
    public final lha d() {
        return descriptor;
    }
}
