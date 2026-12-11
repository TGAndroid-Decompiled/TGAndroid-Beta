package defpackage;
public abstract class yre {
    public static final void a(gc1 gc1Var, dz2 dz2Var, boolean z) {
        Object g;
        dhc dhcVar;
        Object r = gc1Var.r();
        Throwable f = gc1Var.f(r);
        if (f != null) {
            g = new ul9(f);
        } else {
            g = gc1Var.g(r);
        }
        if (z) {
            dz2Var.getClass();
            hr3 hr3Var = (hr3) dz2Var;
            ez2 ez2Var = hr3Var.e;
            Object obj = hr3Var.h;
            qz2 context = ez2Var.getContext();
            Object c = crd.c(context, obj);
            if (c != crd.a) {
                dhcVar = ume.c(ez2Var, context, c);
            } else {
                dhcVar = null;
            }
            try {
                ez2Var.resumeWith(g);
                if (dhcVar != null && !dhcVar.S()) {
                    return;
                }
                crd.a(context, c);
                return;
            } catch (Throwable th) {
                if (dhcVar == null || dhcVar.S()) {
                    crd.a(context, c);
                }
                throw th;
            }
        }
        dz2Var.resumeWith(g);
    }
}
