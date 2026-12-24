package defpackage;

import java.util.concurrent.CancellationException;
public abstract class wv3 extends e4c {
    public int c;

    public wv3(int i) {
        super(0L, false);
        this.c = i;
    }

    public abstract x13 d();

    public Throwable f(Object obj) {
        ru2 ru2Var;
        if (obj instanceof ru2) {
            ru2Var = (ru2) obj;
        } else {
            ru2Var = null;
        }
        if (ru2Var == null) {
            return null;
        }
        return ru2Var.a;
    }

    public final void h(Throwable th) {
        q3f.a(d().getContext(), new Error("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    @Override
    public final void run() {
        euc eucVar;
        try {
            x13 d = d();
            d.getClass();
            uv3 uv3Var = (uv3) d;
            y13 y13Var = uv3Var.e;
            Object obj = uv3Var.h;
            k23 context = y13Var.getContext();
            Object c = g6e.c(context, obj);
            h86 h86Var = null;
            if (c != g6e.a) {
                eucVar = z2f.c(y13Var, context, c);
            } else {
                eucVar = null;
            }
            k23 context2 = y13Var.getContext();
            Object i = i();
            Throwable f = f(i);
            if (f == null) {
                int i2 = this.c;
                boolean z = true;
                if (i2 != 1 && i2 != 2) {
                    z = false;
                }
                if (z) {
                    h86Var = (h86) context2.get(nu7.b);
                }
            }
            if (h86Var != null && !h86Var.isActive()) {
                CancellationException cancellationException = h86Var.getCancellationException();
                c(cancellationException);
                y13Var.resumeWith(jmf.a(cancellationException));
            } else if (f != null) {
                y13Var.resumeWith(new tv9(f));
            } else {
                y13Var.resumeWith(g(i));
            }
            if (eucVar != null && !eucVar.S()) {
                return;
            }
            g6e.a(context, c);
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
