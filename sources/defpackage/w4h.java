package defpackage;

import sun.misc.Unsafe;
public abstract class w4h {
    public static nf3 a(cy2 cy2Var, vu4 vu4Var) {
        ?? b2Var = new b2(sqh.b(cy2Var, c44.a), true);
        b2Var.R(fy2.a, b2Var, vu4Var);
        return b2Var;
    }

    public static xta b(cy2 cy2Var, vu4 vu4Var) {
        ?? b2Var = new b2(sqh.b(cy2Var, c44.a), true);
        b2Var.R(fy2.a, b2Var, vu4Var);
        return b2Var;
    }

    public static final Object c(ux2 ux2Var, vu4 vu4Var, hx2 hx2Var) {
        ux2 a;
        Unsafe unsafe;
        long j;
        ux2 context = hx2Var.getContext();
        if (!((Boolean) ux2Var.fold(Boolean.FALSE, new gn2((byte) 2))).booleanValue()) {
            a = context.plus(ux2Var);
        } else {
            a = sqh.a(context, ux2Var, false);
        }
        s1i.a(a);
        if (a == context) {
            ky9 ky9Var = new ky9(hx2Var, a);
            return bei.a(ky9Var, ky9Var, vu4Var);
        }
        bj5 bj5Var = bj5.b;
        if (lv5.a(a.get(bj5Var), context.get(bj5Var))) {
            wff wffVar = new wff(hx2Var, a);
            ux2 ux2Var2 = wffVar.d;
            Object c = hrg.c(ux2Var2, null);
            try {
                return bei.a(wffVar, wffVar, vu4Var);
            } finally {
                hrg.a(ux2Var2, c);
            }
        }
        ky9 ky9Var2 = new ky9(hx2Var, a);
        try {
            pef.c(c1i.a(((ih0) vu4Var).create(ky9Var2, ky9Var2)), fgf.a);
            do {
                unsafe = jy.a;
                j = zq3.f;
                int intVolatile = unsafe.getIntVolatile(ky9Var2, j);
                if (intVolatile != 0) {
                    if (intVolatile == 2) {
                        Object a2 = hog.a(ky9Var2.v());
                        if (a2 instanceof fq2) {
                            throw ((fq2) a2).a;
                        }
                        return a2;
                    }
                    une.b("Already suspended");
                    return null;
                }
            } while (!unsafe.compareAndSwapInt(ky9Var2, j, 0, 1));
            return dy2.a;
        } catch (Throwable th) {
            ky9Var2.resumeWith(new oi9(th));
            throw th;
        }
    }
}
