package defpackage;

import sun.misc.Unsafe;
public abstract class z2e {
    public static sf3 a(rz2 rz2Var, jv4 jv4Var) {
        ?? c2Var = new c2(dme.b(rz2Var, y44.a), true);
        c2Var.R(uz2.a, c2Var, jv4Var);
        return c2Var;
    }

    public static zxa b(rz2 rz2Var, jv4 jv4Var) {
        ?? c2Var = new c2(dme.b(rz2Var, y44.a), true);
        c2Var.R(uz2.a, c2Var, jv4Var);
        return c2Var;
    }

    public static final Object c(jz2 jz2Var, jv4 jv4Var, wy2 wy2Var) {
        jz2 a;
        Unsafe unsafe;
        long j;
        jz2 context = wy2Var.getContext();
        if (!((Boolean) jz2Var.fold(Boolean.FALSE, new oo2((byte) 2))).booleanValue()) {
            a = context.plus(jz2Var);
        } else {
            a = dme.a(context, jz2Var, false);
        }
        tye.a(a);
        if (a == context) {
            a1a a1aVar = new a1a(wy2Var, a);
            return oaf.a(a1aVar, a1aVar, jv4Var);
        }
        gl2 gl2Var = gl2.b;
        if (yv5.a(a.get(gl2Var), context.get(gl2Var))) {
            ngc ngcVar = new ngc(wy2Var, a);
            jz2 jz2Var2 = ngcVar.d;
            Object c = mqd.c(jz2Var2, null);
            try {
                return oaf.a(ngcVar, ngcVar, jv4Var);
            } finally {
                mqd.a(jz2Var2, c);
            }
        }
        a1a a1aVar2 = new a1a(wy2Var, a);
        try {
            gfc.c(hye.a(((og0) jv4Var).create(a1aVar2, a1aVar2)), vgc.a);
            do {
                unsafe = rx.a;
                j = br3.f;
                int intVolatile = unsafe.getIntVolatile(a1aVar2, j);
                if (intVolatile != 0) {
                    if (intVolatile == 2) {
                        Object a2 = lnd.a(a1aVar2.v());
                        if (a2 instanceof pr2) {
                            throw ((pr2) a2).a;
                        }
                        return a2;
                    }
                    xob.c("Already suspended");
                    return null;
                }
            } while (!unsafe.compareAndSwapInt(a1aVar2, j, 0, 1));
            return sz2.a;
        } catch (Throwable th) {
            a1aVar2.resumeWith(new xk9(th));
            throw th;
        }
    }
}
