package defpackage;

import sun.misc.Unsafe;
public abstract class w5e {
    public static og3 a(l03 l03Var, jw4 jw4Var) {
        ?? c2Var = new c2(hpe.b(l03Var, v54.a), true);
        c2Var.R(o03.a, c2Var, jw4Var);
        return c2Var;
    }

    public static o0b b(l03 l03Var, jw4 jw4Var) {
        ?? c2Var = new c2(hpe.b(l03Var, v54.a), true);
        c2Var.R(o03.a, c2Var, jw4Var);
        return c2Var;
    }

    public static final Object c(d03 d03Var, jw4 jw4Var, qz2 qz2Var) {
        d03 a;
        Unsafe unsafe;
        long j;
        d03 context = qz2Var.getContext();
        if (!((Boolean) d03Var.fold(Boolean.FALSE, new jp2((byte) 2))).booleanValue()) {
            a = context.plus(d03Var);
        } else {
            a = hpe.a(context, d03Var, false);
        }
        w1f.a(a);
        if (a == context) {
            j3a j3aVar = new j3a(qz2Var, a);
            return pdf.a(j3aVar, j3aVar, jw4Var);
        }
        bm2 bm2Var = bm2.b;
        if (gy5.a(a.get(bm2Var), context.get(bm2Var))) {
            hjc hjcVar = new hjc(qz2Var, a);
            d03 d03Var2 = hjcVar.d;
            Object c = itd.c(d03Var2, null);
            try {
                return pdf.a(hjcVar, hjcVar, jw4Var);
            } finally {
                itd.a(d03Var2, c);
            }
        }
        j3a j3aVar2 = new j3a(qz2Var, a);
        try {
            zhc.c(h1f.a(((yg0) jw4Var).create(j3aVar2, j3aVar2)), qjc.a);
            do {
                unsafe = cy.a;
                j = zr3.f;
                int intVolatile = unsafe.getIntVolatile(j3aVar2, j);
                if (intVolatile != 0) {
                    if (intVolatile == 2) {
                        Object a2 = iqd.a(j3aVar2.v());
                        if (a2 instanceof js2) {
                            throw ((js2) a2).a;
                        }
                        return a2;
                    }
                    vrb.b("Already suspended");
                    return null;
                }
            } while (!unsafe.compareAndSwapInt(j3aVar2, j, 0, 1));
            return m03.a;
        } catch (Throwable th) {
            j3aVar2.resumeWith(new dn9(th));
            throw th;
        }
    }
}
