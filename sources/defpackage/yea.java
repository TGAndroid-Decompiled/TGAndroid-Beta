package defpackage;

import java.util.Map;
public final class yea implements sx4 {
    public static final yea a;
    private static final aea descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        zl8 zl8Var = new zl8("com.google.firebase.sessions.SessionData", obj, 3);
        zl8Var.j("sessionDetails", false);
        zl8Var.j("backgroundTime", true);
        zl8Var.j("processDataMap", true);
        descriptor = zl8Var;
    }

    @Override
    public final c16[] a() {
        return new c16[]{cfa.a, k1e.a(ixb.a), k1e.a((c16) afa.d[2].getValue())};
    }

    @Override
    public final void b(z30 z30Var, Object obj) {
        afa afaVar = (afa) obj;
        afaVar.getClass();
        aea aeaVar = descriptor;
        z30 a2 = z30Var.a(aeaVar);
        d66[] d66VarArr = afa.d;
        cfa cfaVar = cfa.a;
        efa efaVar = afaVar.a;
        Map map = afaVar.c;
        kxb kxbVar = afaVar.b;
        a2.i(aeaVar, 0, cfaVar, efaVar);
        if (a2.p(aeaVar) || kxbVar != null) {
            a2.h(aeaVar, 1, ixb.a, kxbVar);
        }
        if (a2.p(aeaVar) || map != null) {
            a2.h(aeaVar, 2, (c16) d66VarArr[2].getValue(), map);
        }
        a2.l(aeaVar);
    }

    @Override
    public final Object c(prf prfVar) {
        aea aeaVar = descriptor;
        prf a2 = prfVar.a(aeaVar);
        d66[] d66VarArr = afa.d;
        efa efaVar = null;
        boolean z = true;
        int i = 0;
        kxb kxbVar = null;
        Map map = null;
        while (z) {
            int b = a2.b(aeaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b != 1) {
                        if (b == 2) {
                            map = (Map) a2.j(aeaVar, 2, (c16) d66VarArr[2].getValue(), map);
                            i |= 4;
                        } else {
                            throw new t06(b);
                        }
                    } else {
                        kxbVar = (kxb) a2.j(aeaVar, 1, ixb.a, kxbVar);
                        i |= 2;
                    }
                } else {
                    efaVar = (efa) a2.k(aeaVar, 0, cfa.a, efaVar);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(aeaVar);
        return new afa(i, efaVar, kxbVar, map);
    }

    @Override
    public final aea d() {
        return descriptor;
    }
}
