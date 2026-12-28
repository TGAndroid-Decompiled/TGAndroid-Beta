package defpackage;
public final class wha implements c05 {
    public static final wha a;
    private static final uga descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        gp8 gp8Var = new gp8("com.google.firebase.sessions.SessionDetails", obj, 4);
        gp8Var.j("sessionId", false);
        gp8Var.j("firstSessionId", false);
        gp8Var.j("sessionIndex", false);
        gp8Var.j("sessionStartTimestampUs", false);
        descriptor = gp8Var;
    }

    @Override
    public final d46[] a() {
        flb flbVar = flb.a;
        return new d46[]{flbVar, flbVar, jy5.a, wo6.a};
    }

    @Override
    public final void b(d50 d50Var, Object obj) {
        yha yhaVar = (yha) obj;
        yhaVar.getClass();
        uga ugaVar = descriptor;
        d50 a2 = d50Var.a(ugaVar);
        String str = yhaVar.a;
        str.getClass();
        a2.c(ugaVar, 0);
        a2.k(str);
        String str2 = yhaVar.b;
        str2.getClass();
        a2.c(ugaVar, 1);
        a2.k(str2);
        int i = yhaVar.c;
        a2.c(ugaVar, 2);
        a2.d(i);
        a2.f(ugaVar, 3, yhaVar.d);
        a2.l(ugaVar);
    }

    @Override
    public final Object c(iii iiiVar) {
        uga ugaVar = descriptor;
        iii a2 = iiiVar.a(ugaVar);
        int i = 0;
        int i2 = 0;
        String str = null;
        String str2 = null;
        long j = 0;
        boolean z = true;
        while (z) {
            int c = a2.c(ugaVar);
            if (c != -1) {
                if (c != 0) {
                    if (c != 1) {
                        if (c != 2) {
                            if (c == 3) {
                                j = a2.h(ugaVar, 3);
                                i |= 8;
                            } else {
                                throw new u36(c);
                            }
                        } else {
                            i2 = a2.e(ugaVar, 2);
                            i |= 4;
                        }
                    } else {
                        str2 = a2.n(ugaVar, 1);
                        i |= 2;
                    }
                } else {
                    str = a2.n(ugaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(ugaVar);
        return new yha(i, str, str2, i2, j);
    }

    @Override
    public final uga d() {
        return descriptor;
    }
}
