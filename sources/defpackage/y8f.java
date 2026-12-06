package defpackage;
public abstract class y8f {
    public static final Object a(long j, ov4 ov4Var, bz2 bz2Var) {
        Object tr2Var;
        Object C;
        if (j > 0) {
            h0c h0cVar = new h0c(j, bz2Var);
            xye.c(h0cVar, true, new mr3(tqe.b(h0cVar.e.getContext()).a(h0cVar.f, h0cVar, h0cVar.d)));
            try {
                nfc.a(2, ov4Var);
                tr2Var = ov4Var.invoke(h0cVar, h0cVar);
            } catch (Throwable th) {
                tr2Var = new tr2(th, false);
            }
            Object obj = xz2.a;
            if (tr2Var != obj && (C = h0cVar.C(tr2Var)) != qnd.b) {
                if (C instanceof tr2) {
                    Throwable th2 = ((tr2) C).a;
                    if ((th2 instanceof g0c) && ((g0c) th2).a == h0cVar) {
                        if (tr2Var instanceof tr2) {
                            throw ((tr2) tr2Var).a;
                        }
                    } else {
                        throw th2;
                    }
                } else {
                    tr2Var = qnd.a(C);
                }
                return tr2Var;
            }
            return obj;
        }
        throw new g0c("Timed out immediately", null);
    }
}
