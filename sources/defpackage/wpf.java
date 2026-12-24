package defpackage;
public abstract class wpf {
    public static final Object a(long j, q15 q15Var, x13 x13Var) {
        Object ru2Var;
        Object C;
        if (j > 0) {
            ndc ndcVar = new ndc(j, x13Var);
            qff.c(ndcVar, true, new bw3(t6f.b(ndcVar.e.getContext()).a(ndcVar.f, ndcVar, ndcVar.d)));
            try {
                wsc.a(2, q15Var);
                ru2Var = q15Var.invoke(ndcVar, ndcVar);
            } catch (Throwable th) {
                ru2Var = new ru2(th, false);
            }
            Object obj = t23.a;
            if (ru2Var != obj && (C = ndcVar.C(ru2Var)) != e3e.b) {
                if (C instanceof ru2) {
                    Throwable th2 = ((ru2) C).a;
                    if ((th2 instanceof mdc) && ((mdc) th2).a == ndcVar) {
                        if (ru2Var instanceof ru2) {
                            throw ((ru2) ru2Var).a;
                        }
                    } else {
                        throw th2;
                    }
                } else {
                    ru2Var = e3e.a(C);
                }
                return ru2Var;
            }
            return obj;
        }
        throw new mdc("Timed out immediately", null);
    }
}
