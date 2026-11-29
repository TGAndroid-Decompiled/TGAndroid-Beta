package defpackage;

import sun.misc.Unsafe;
public abstract class vxd {
    public static cf3 a(az2 az2Var, kt4 kt4Var) {
        ?? c2Var = new c2(wge.b(az2Var, z34.a), true);
        c2Var.R(dz2.a, c2Var, kt4Var);
        return c2Var;
    }

    public static pta b(az2 az2Var, kt4 kt4Var) {
        ?? c2Var = new c2(wge.b(az2Var, z34.a), true);
        c2Var.R(dz2.a, c2Var, kt4Var);
        return c2Var;
    }

    public static final Object c(sy2 sy2Var, kt4 kt4Var, fy2 fy2Var) {
        sy2 a;
        Unsafe unsafe;
        long j;
        sy2 context = fy2Var.getContext();
        if (!((Boolean) sy2Var.fold(Boolean.FALSE, new eo2((byte) 2))).booleanValue()) {
            a = context.plus(sy2Var);
        } else {
            a = wge.a(context, sy2Var, false);
        }
        qte.a(a);
        if (a == context) {
            cx9 cx9Var = new cx9(fy2Var, a);
            return j5f.a(cx9Var, cx9Var, kt4Var);
        }
        yk2 yk2Var = yk2.b;
        if (pt5.a(a.get(yk2Var), context.get(yk2Var))) {
            acc accVar = new acc(fy2Var, a);
            sy2 sy2Var2 = accVar.d;
            Object c = lld.c(sy2Var2, null);
            try {
                return j5f.a(accVar, accVar, kt4Var);
            } finally {
                lld.a(sy2Var2, c);
            }
        }
        cx9 cx9Var2 = new cx9(fy2Var, a);
        try {
            tac.c(hte.a(((qg0) kt4Var).create(cx9Var2, cx9Var2)), icc.a);
            do {
                unsafe = fy.a;
                j = gq3.f;
                int intVolatile = unsafe.getIntVolatile(cx9Var2, j);
                if (intVolatile != 0) {
                    if (intVolatile == 2) {
                        Object a2 = mid.a(cx9Var2.v());
                        if (a2 instanceof er2) {
                            throw ((er2) a2).a;
                        }
                        return a2;
                    }
                    okb.g("Already suspended");
                    return null;
                }
            } while (!unsafe.compareAndSwapInt(cx9Var2, j, 0, 1));
            return bz2.a;
        } catch (Throwable th) {
            cx9Var2.resumeWith(new ah9(th));
            throw th;
        }
    }
}
