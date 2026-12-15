package defpackage;

import java.util.concurrent.CancellationException;
public abstract class zr3 extends wtb {
    public int c;

    public zr3(int i) {
        super(0L, false);
        this.c = i;
    }

    public abstract qz2 d();

    public Throwable f(Object obj) {
        js2 js2Var;
        if (obj instanceof js2) {
            js2Var = (js2) obj;
        } else {
            js2Var = null;
        }
        if (js2Var == null) {
            return null;
        }
        return js2Var.a;
    }

    public final void h(Throwable th) {
        qpe.a(d().getContext(), new Error("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    @Override
    public final void run() {
        djc djcVar;
        try {
            qz2 d = d();
            d.getClass();
            xr3 xr3Var = (xr3) d;
            rz2 rz2Var = xr3Var.e;
            Object obj = xr3Var.h;
            d03 context = rz2Var.getContext();
            Object c = etd.c(context, obj);
            r16 r16Var = null;
            if (c != etd.a) {
                djcVar = dpe.c(rz2Var, context, c);
            } else {
                djcVar = null;
            }
            d03 context2 = rz2Var.getContext();
            Object i = i();
            Throwable f = f(i);
            if (f == null) {
                int i2 = this.c;
                boolean z = true;
                if (i2 != 1 && i2 != 2) {
                    z = false;
                }
                if (z) {
                    r16Var = (r16) context2.get(zl5.c);
                }
            }
            if (r16Var != null && !r16Var.isActive()) {
                CancellationException cancellationException = r16Var.getCancellationException();
                c(cancellationException);
                rz2Var.resumeWith(a9f.a(cancellationException));
            } else if (f != null) {
                rz2Var.resumeWith(new an9(f));
            } else {
                rz2Var.resumeWith(g(i));
            }
            if (djcVar != null && !djcVar.S()) {
                return;
            }
            etd.a(context, c);
        } catch (Throwable th) {
            h(th);
        }
    }

    public void c(CancellationException cancellationException) {
    }

    public Object g(Object obj) {
        return obj;
    }
}
