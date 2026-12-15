package defpackage;
public final class yia implements dz4 {
    public static final yia a;
    private static final rha descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        rp8 rp8Var = new rp8("com.google.firebase.sessions.SessionDetails", obj, 4);
        rp8Var.j("sessionId", false);
        rp8Var.j("firstSessionId", false);
        rp8Var.j("sessionIndex", false);
        rp8Var.j("sessionStartTimestampUs", false);
        descriptor = rp8Var;
    }

    @Override
    public final w36[] a() {
        hnb hnbVar = hnb.a;
        return new w36[]{hnbVar, hnbVar, vx5.a, vo6.a};
    }

    @Override
    public final void b(k40 k40Var, Object obj) {
        aja ajaVar = (aja) obj;
        ajaVar.getClass();
        rha rhaVar = descriptor;
        k40 a2 = k40Var.a(rhaVar);
        String str = ajaVar.a;
        str.getClass();
        a2.c(rhaVar, 0);
        a2.k(str);
        String str2 = ajaVar.b;
        str2.getClass();
        a2.c(rhaVar, 1);
        a2.k(str2);
        int i = ajaVar.c;
        a2.c(rhaVar, 2);
        a2.d(i);
        a2.f(rhaVar, 3, ajaVar.d);
        a2.l(rhaVar);
    }

    @Override
    public final Object c(cwf cwfVar) {
        rha rhaVar = descriptor;
        cwf a2 = cwfVar.a(rhaVar);
        int i = 0;
        int i2 = 0;
        String str = null;
        String str2 = null;
        long j = 0;
        boolean z = true;
        while (z) {
            int b = a2.b(rhaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b != 1) {
                        if (b != 2) {
                            if (b == 3) {
                                j = a2.h(rhaVar, 3);
                                i |= 8;
                            } else {
                                throw new n36(b);
                            }
                        } else {
                            i2 = a2.f(rhaVar, 2);
                            i |= 4;
                        }
                    } else {
                        str2 = a2.n(rhaVar, 1);
                        i |= 2;
                    }
                } else {
                    str = a2.n(rhaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(rhaVar);
        return new aja(i, str, str2, i2, j);
    }

    @Override
    public final rha d() {
        return descriptor;
    }
}
