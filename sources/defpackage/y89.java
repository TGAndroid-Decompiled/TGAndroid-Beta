package defpackage;

import android.text.TextUtils;
public final class y89 implements qmc {
    public final byte a;
    public final g99 b;
    public final String c;

    public y89(g99 g99Var, String str, byte b) {
        this.a = b;
        this.b = g99Var;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        String str = this.c;
        g99 g99Var = this.b;
        r79 r79Var = (r79) obj;
        switch (b) {
            case 0:
                if (TextUtils.equals(g99Var.d, str)) {
                    if (g99Var.u0 == null) {
                        z = true;
                    }
                    g99Var.u0 = r79Var;
                    if (!g99Var.w0) {
                        if (z) {
                            g99Var.t0.a(r79Var);
                            g99Var.invalidate();
                            return;
                        }
                        g99Var.i1(r79Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (TextUtils.equals(g99Var.e, str)) {
                    g99Var.v0 = r79Var;
                    if (g99Var.w0 && g99Var.x0 && g99Var.B0) {
                        g99Var.B0 = false;
                        g99Var.A0 = System.currentTimeMillis() + 60000;
                        g99Var.C2 = -1;
                    }
                    if (g99Var.w0) {
                        g99Var.i1(r79Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
