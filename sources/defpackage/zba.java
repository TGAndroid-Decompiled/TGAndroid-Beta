package defpackage;

import java.util.Map;
public final class zba implements hv4 {
    public static final zba a;
    private static final bba descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        wi8 wi8Var = new wi8("com.google.firebase.sessions.SessionData", obj, 3);
        wi8Var.j("sessionDetails", false);
        wi8Var.j("backgroundTime", true);
        wi8Var.j("processDataMap", true);
        descriptor = wi8Var;
    }

    @Override
    public final iy5[] a() {
        return new iy5[]{dca.a, ixd.a(cub.a), ixd.a((iy5) bca.d[2].getValue())};
    }

    @Override
    public final void b(c30 c30Var, Object obj) {
        bca bcaVar = (bca) obj;
        bcaVar.getClass();
        bba bbaVar = descriptor;
        c30 a2 = c30Var.a(bbaVar);
        j36[] j36VarArr = bca.d;
        dca dcaVar = dca.a;
        fca fcaVar = bcaVar.a;
        Map map = bcaVar.c;
        eub eubVar = bcaVar.b;
        a2.i(bbaVar, 0, dcaVar, fcaVar);
        if (a2.p(bbaVar) || eubVar != null) {
            a2.h(bbaVar, 1, cub.a, eubVar);
        }
        if (a2.p(bbaVar) || map != null) {
            a2.h(bbaVar, 2, (iy5) j36VarArr[2].getValue(), map);
        }
        a2.l(bbaVar);
    }

    @Override
    public final Object c(vnf vnfVar) {
        bba bbaVar = descriptor;
        vnf a2 = vnfVar.a(bbaVar);
        j36[] j36VarArr = bca.d;
        fca fcaVar = null;
        boolean z = true;
        int i = 0;
        eub eubVar = null;
        Map map = null;
        while (z) {
            int b = a2.b(bbaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b != 1) {
                        if (b == 2) {
                            map = (Map) a2.j(bbaVar, 2, (iy5) j36VarArr[2].getValue(), map);
                            i |= 4;
                        } else {
                            throw new zx5(b);
                        }
                    } else {
                        eubVar = (eub) a2.j(bbaVar, 1, cub.a, eubVar);
                        i |= 2;
                    }
                } else {
                    fcaVar = (fca) a2.k(bbaVar, 0, dca.a, fcaVar);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(bbaVar);
        return new bca(i, fcaVar, eubVar, map);
    }

    @Override
    public final bba d() {
        return descriptor;
    }
}
