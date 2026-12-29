package defpackage;
public abstract class z3i {
    public static final Object a(long j, lx4 lx4Var, wy2 wy2Var) {
        Object vr2Var;
        Object C;
        if (j > 0) {
            uqe uqeVar = new uqe(j, wy2Var);
            mth.c(uqeVar, true, new vs3(qkh.b(uqeVar.e.getContext()).a(uqeVar.f, uqeVar, uqeVar.d)));
            try {
                k6f.a(2, lx4Var);
                vr2Var = lx4Var.invoke(uqeVar, uqeVar);
            } catch (Throwable th) {
                vr2Var = new vr2(th, false);
            }
            Object obj = sz2.a;
            if (vr2Var != obj && (C = uqeVar.C(vr2Var)) != ogg.b) {
                if (C instanceof vr2) {
                    Throwable th2 = ((vr2) C).a;
                    if ((th2 instanceof tqe) && ((tqe) th2).a == uqeVar) {
                        if (vr2Var instanceof vr2) {
                            throw ((vr2) vr2Var).a;
                        }
                    } else {
                        throw th2;
                    }
                } else {
                    vr2Var = ogg.a(C);
                }
                return vr2Var;
            }
            return obj;
        }
        throw new tqe("Timed out immediately", null);
    }
}
