package defpackage;
public abstract class z5f {
    public static final Object a(long j, gu4 gu4Var, dy2 dy2Var) {
        Object br2Var;
        Object C;
        if (j > 0) {
            nxb nxbVar = new nxb(j, dy2Var);
            bwe.c(nxbVar, true, new lq3(wne.b(nxbVar.e.getContext()).a(nxbVar.f, nxbVar, nxbVar.d)));
            try {
                rcc.a(2, gu4Var);
                br2Var = gu4Var.invoke(nxbVar, nxbVar);
            } catch (Throwable th) {
                br2Var = new br2(th, false);
            }
            Object obj = zy2.a;
            if (br2Var != obj && (C = nxbVar.C(br2Var)) != skd.b) {
                if (C instanceof br2) {
                    Throwable th2 = ((br2) C).a;
                    if ((th2 instanceof mxb) && ((mxb) th2).a == nxbVar) {
                        if (br2Var instanceof br2) {
                            throw ((br2) br2Var).a;
                        }
                    } else {
                        throw th2;
                    }
                } else {
                    br2Var = skd.a(C);
                }
                return br2Var;
            }
            return obj;
        }
        throw new mxb("Timed out immediately", null);
    }
}
