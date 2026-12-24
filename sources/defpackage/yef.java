package defpackage;
public abstract class yef {
    public static final Object a(long j, ow4 ow4Var, nz2 nz2Var) {
        Object hs2Var;
        Object C;
        if (j > 0) {
            p5c p5cVar = new p5c(j, nz2Var);
            x4f.c(p5cVar, true, new is3(pwe.b(p5cVar.e.getContext()).a(p5cVar.f, p5cVar, p5cVar.d)));
            try {
                nkc.a(2, ow4Var);
                hs2Var = ow4Var.invoke(p5cVar, p5cVar);
            } catch (Throwable th) {
                hs2Var = new hs2(th, false);
            }
            Object obj = j03.a;
            if (hs2Var != obj && (C = p5cVar.C(hs2Var)) != ltd.b) {
                if (C instanceof hs2) {
                    Throwable th2 = ((hs2) C).a;
                    if ((th2 instanceof o5c) && ((o5c) th2).a == p5cVar) {
                        if (hs2Var instanceof hs2) {
                            throw ((hs2) hs2Var).a;
                        }
                    } else {
                        throw th2;
                    }
                } else {
                    hs2Var = ltd.a(C);
                }
                return hs2Var;
            }
            return obj;
        }
        throw new o5c("Timed out immediately", null);
    }
}
