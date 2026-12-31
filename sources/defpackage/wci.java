package defpackage;
public abstract class wci {
    public static final Object a(long j, vu4 vu4Var, hx2 hx2Var) {
        Object fq2Var;
        Object C;
        if (j > 0) {
            rze rzeVar = new rze(j, hx2Var);
            s1i.c(rzeVar, true, new fr3(cth.b(rzeVar.e.getContext()).a(rzeVar.f, rzeVar, rzeVar.d)));
            try {
                pef.a(2, vu4Var);
                fq2Var = vu4Var.invoke(rzeVar, rzeVar);
            } catch (Throwable th) {
                fq2Var = new fq2(th, false);
            }
            Object obj = dy2.a;
            if (fq2Var != obj && (C = rzeVar.C(fq2Var)) != hog.b) {
                if (C instanceof fq2) {
                    Throwable th2 = ((fq2) C).a;
                    if ((th2 instanceof qze) && ((qze) th2).a == rzeVar) {
                        if (fq2Var instanceof fq2) {
                            throw ((fq2) fq2Var).a;
                        }
                    } else {
                        throw th2;
                    }
                } else {
                    fq2Var = hog.a(C);
                }
                return fq2Var;
            }
            return obj;
        }
        throw new qze("Timed out immediately", null);
    }
}
