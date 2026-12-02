package defpackage;

import java.util.Map;
public final class zea implements tx4 {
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
    public final d16[] a() {
        return new d16[]{dfa.a, l1e.a(jxb.a), l1e.a((d16) bfa.d[2].getValue())};
    }

    @Override
    public final void b(z30 z30Var, Object obj) {
        bfa bfaVar = (bfa) obj;
        bfaVar.getClass();
        bea beaVar = descriptor;
        z30 a2 = z30Var.a(beaVar);
        e66[] e66VarArr = bfa.d;
        dfa dfaVar = dfa.a;
        ffa ffaVar = bfaVar.a;
        Map map = bfaVar.c;
        lxb lxbVar = bfaVar.b;
        a2.i(beaVar, 0, dfaVar, ffaVar);
        if (a2.p(beaVar) || lxbVar != null) {
            a2.h(beaVar, 1, jxb.a, lxbVar);
        }
        if (a2.p(beaVar) || map != null) {
            a2.h(beaVar, 2, (d16) e66VarArr[2].getValue(), map);
        }
        a2.l(beaVar);
    }

    @Override
    public final Object c(qrf qrfVar) {
        bea beaVar = descriptor;
        qrf a2 = qrfVar.a(beaVar);
        e66[] e66VarArr = bfa.d;
        ffa ffaVar = null;
        boolean z = true;
        int i = 0;
        lxb lxbVar = null;
        Map map = null;
        while (z) {
            int b = a2.b(beaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b != 1) {
                        if (b == 2) {
                            map = (Map) a2.j(beaVar, 2, (d16) e66VarArr[2].getValue(), map);
                            i |= 4;
                        } else {
                            throw new u06(b);
                        }
                    } else {
                        lxbVar = (lxb) a2.j(beaVar, 1, jxb.a, lxbVar);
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
        return new bfa(i, ffaVar, lxbVar, map);
    }

    @Override
    public final bea d() {
        return descriptor;
    }
}
