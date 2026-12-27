package defpackage;
public abstract class yqg {
    public static final void a(td1 td1Var, p13 p13Var, boolean z) {
        Object g;
        ide ideVar;
        Object r = td1Var.r();
        Throwable f = td1Var.f(r);
        if (f != null) {
            g = new ov9(f);
        } else {
            g = td1Var.g(r);
        }
        if (z) {
            p13Var.getClass();
            ov3 ov3Var = (ov3) p13Var;
            q13 q13Var = ov3Var.e;
            Object obj = ov3Var.h;
            c23 context = q13Var.getContext();
            Object c = opf.c(context, obj);
            if (c != opf.a) {
                ideVar = lmg.c(q13Var, context, c);
            } else {
                ideVar = null;
            }
            try {
                q13Var.resumeWith(g);
                if (ideVar != null && !ideVar.S()) {
                    return;
                }
                opf.a(context, c);
                return;
            } catch (Throwable th) {
                if (ideVar == null || ideVar.S()) {
                    opf.a(context, c);
                }
                throw th;
            }
        }
        p13Var.resumeWith(g);
    }
}
