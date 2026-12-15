package defpackage;
public abstract class wte {
    public static final void a(jc1 jc1Var, qz2 qz2Var, boolean z) {
        Object g;
        wic wicVar;
        Object r = jc1Var.r();
        Throwable f = jc1Var.f(r);
        if (f != null) {
            g = new xm9(f);
        } else {
            g = jc1Var.g(r);
        }
        if (z) {
            qz2Var.getClass();
            vr3 vr3Var = (vr3) qz2Var;
            rz2 rz2Var = vr3Var.e;
            Object obj = vr3Var.h;
            d03 context = rz2Var.getContext();
            Object c = usd.c(context, obj);
            if (c != usd.a) {
                wicVar = toe.c(rz2Var, context, c);
            } else {
                wicVar = null;
            }
            try {
                rz2Var.resumeWith(g);
                if (wicVar != null && !wicVar.S()) {
                    return;
                }
                usd.a(context, c);
                return;
            } catch (Throwable th) {
                if (wicVar == null || wicVar.S()) {
                    usd.a(context, c);
                }
                throw th;
            }
        }
        qz2Var.resumeWith(g);
    }
}
