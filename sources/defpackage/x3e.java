package defpackage;

import sun.misc.Unsafe;
public abstract class x3e {
    public static cg3 a(b03 b03Var, tv4 tv4Var) {
        ?? c2Var = new c2(cne.b(b03Var, g54.a), true);
        c2Var.R(e03.a, c2Var, tv4Var);
        return c2Var;
    }

    public static eza b(b03 b03Var, tv4 tv4Var) {
        ?? c2Var = new c2(cne.b(b03Var, g54.a), true);
        c2Var.R(e03.a, c2Var, tv4Var);
        return c2Var;
    }

    public static final Object c(tz2 tz2Var, tv4 tv4Var, gz2 gz2Var) {
        tz2 a;
        Unsafe unsafe;
        long j;
        tz2 context = gz2Var.getContext();
        if (!((Boolean) tz2Var.fold(Boolean.FALSE, new xo2((byte) 2))).booleanValue()) {
            a = context.plus(tz2Var);
        } else {
            a = cne.a(context, tz2Var, false);
        }
        wze.a(a);
        if (a == context) {
            g2a g2aVar = new g2a(gz2Var, a);
            return qbf.a(g2aVar, g2aVar, tv4Var);
        }
        pl2 pl2Var = pl2.b;
        if (hx5.a(a.get(pl2Var), context.get(pl2Var))) {
            ohc ohcVar = new ohc(gz2Var, a);
            tz2 tz2Var2 = ohcVar.d;
            Object c = jrd.c(tz2Var2, null);
            try {
                return qbf.a(ohcVar, ohcVar, tv4Var);
            } finally {
                jrd.a(tz2Var2, c);
            }
        }
        g2a g2aVar2 = new g2a(gz2Var, a);
        try {
            hgc.c(ize.a(((yg0) tv4Var).create(g2aVar2, g2aVar2)), whc.a);
            do {
                unsafe = cy.a;
                j = jr3.f;
                int intVolatile = unsafe.getIntVolatile(g2aVar2, j);
                if (intVolatile != 0) {
                    if (intVolatile == 2) {
                        Object a2 = jod.a(g2aVar2.v());
                        if (a2 instanceof yr2) {
                            throw ((yr2) a2).a;
                        }
                        return a2;
                    }
                    bqb.d("Already suspended");
                    return null;
                }
            } while (!unsafe.compareAndSwapInt(g2aVar2, j, 0, 1));
            return c03.a;
        } catch (Throwable th) {
            g2aVar2.resumeWith(new cm9(th));
            throw th;
        }
    }
}
