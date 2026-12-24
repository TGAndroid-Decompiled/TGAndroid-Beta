package defpackage;

import sun.misc.Unsafe;
public abstract class y8e {
    public static lg3 a(i03 i03Var, ow4 ow4Var) {
        ?? c2Var = new c2(ese.b(i03Var, t54.a), true);
        c2Var.R(l03.a, c2Var, ow4Var);
        return c2Var;
    }

    public static i2b b(i03 i03Var, ow4 ow4Var) {
        ?? c2Var = new c2(ese.b(i03Var, t54.a), true);
        c2Var.R(l03.a, c2Var, ow4Var);
        return c2Var;
    }

    public static final Object c(a03 a03Var, ow4 ow4Var, nz2 nz2Var) {
        a03 a;
        Unsafe unsafe;
        long j;
        a03 context = nz2Var.getContext();
        if (!((Boolean) a03Var.fold(Boolean.FALSE, new hp2((byte) 2))).booleanValue()) {
            a = context.plus(a03Var);
        } else {
            a = ese.a(context, a03Var, false);
        }
        y4f.a(a);
        if (a == context) {
            d5a d5aVar = new d5a(nz2Var, a);
            return ugf.a(d5aVar, d5aVar, ow4Var);
        }
        bm2 bm2Var = bm2.b;
        if (ry5.a(a.get(bm2Var), context.get(bm2Var))) {
            vlc vlcVar = new vlc(nz2Var, a);
            a03 a03Var2 = vlcVar.d;
            Object c = qwd.c(a03Var2, null);
            try {
                return ugf.a(vlcVar, vlcVar, ow4Var);
            } finally {
                qwd.a(a03Var2, c);
            }
        }
        d5a d5aVar2 = new d5a(nz2Var, a);
        try {
            k88.b(m4f.a(((yg0) ow4Var).create(d5aVar2, d5aVar2)), emc.a);
            do {
                unsafe = cy.a;
                j = cs3.f;
                int intVolatile = unsafe.getIntVolatile(d5aVar2, j);
                if (intVolatile != 0) {
                    if (intVolatile == 2) {
                        Object a2 = ltd.a(d5aVar2.v());
                        if (a2 instanceof hs2) {
                            throw ((hs2) a2).a;
                        }
                        return a2;
                    }
                    cub.b("Already suspended");
                    return null;
                }
            } while (!unsafe.compareAndSwapInt(d5aVar2, j, 0, 1));
            return j03.a;
        } catch (Throwable th) {
            d5aVar2.resumeWith(new ap9(th));
            throw th;
        }
    }
}
