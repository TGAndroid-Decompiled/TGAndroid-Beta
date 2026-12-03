package defpackage;

import java.util.Map;
public final class zea implements ux4 {
    public static final zea a;
    private static final bea descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        am8 am8Var = new am8("com.google.firebase.sessions.SessionData", obj, 3);
        am8Var.j("sessionDetails", false);
        am8Var.j("backgroundTime", true);
        am8Var.j("processDataMap", true);
        descriptor = am8Var;
    }

    @Override
    public final e16[] a() {
        return new e16[]{dfa.a, k1e.a(ixb.a), k1e.a((e16) bfa.d[2].getValue())};
    }

    @Override
    public final void b(a40 a40Var, Object obj) {
        bfa bfaVar = (bfa) obj;
        bfaVar.getClass();
        bea beaVar = descriptor;
        a40 a2 = a40Var.a(beaVar);
        f66[] f66VarArr = bfa.d;
        dfa dfaVar = dfa.a;
        ffa ffaVar = bfaVar.a;
        Map map = bfaVar.c;
        kxb kxbVar = bfaVar.b;
        a2.i(beaVar, 0, dfaVar, ffaVar);
        if (a2.p(beaVar) || kxbVar != null) {
            a2.h(beaVar, 1, ixb.a, kxbVar);
        }
        if (a2.p(beaVar) || map != null) {
            a2.h(beaVar, 2, (e16) f66VarArr[2].getValue(), map);
        }
        a2.l(beaVar);
    }

    @Override
    public final Object c(prf prfVar) {
        bea beaVar = descriptor;
        prf a2 = prfVar.a(beaVar);
        f66[] f66VarArr = bfa.d;
        ffa ffaVar = null;
        boolean z = true;
        int i = 0;
        kxb kxbVar = null;
        Map map = null;
        while (z) {
            int b = a2.b(beaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b != 1) {
                        if (b == 2) {
                            map = (Map) a2.j(beaVar, 2, (e16) f66VarArr[2].getValue(), map);
                            i |= 4;
                        } else {
                            throw new v06(b);
                        }
                    } else {
                        kxbVar = (kxb) a2.j(beaVar, 1, ixb.a, kxbVar);
                        i |= 2;
                    }
                } else {
                    ffaVar = (ffa) a2.k(beaVar, 0, dfa.a, ffaVar);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(beaVar);
        return new bfa(i, ffaVar, kxbVar, map);
    }

    @Override
    public final bea d() {
        return descriptor;
    }
}
