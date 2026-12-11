package defpackage;

import android.text.TextUtils;
public final class x79 implements xkc {
    public final byte a;
    public final f89 b;
    public final String c;

    public x79(f89 f89Var, String str, byte b) {
        this.a = b;
        this.b = f89Var;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        String str = this.c;
        f89 f89Var = this.b;
        q69 q69Var = (q69) obj;
        switch (b) {
            case 0:
                if (TextUtils.equals(f89Var.d, str)) {
                    if (f89Var.u0 == null) {
                        z = true;
                    }
                    f89Var.u0 = q69Var;
                    if (!f89Var.w0) {
                        if (z) {
                            f89Var.t0.a(q69Var);
                            f89Var.invalidate();
                            return;
                        }
                        f89Var.i1(q69Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (TextUtils.equals(f89Var.e, str)) {
                    f89Var.v0 = q69Var;
                    if (f89Var.w0 && f89Var.x0 && f89Var.B0) {
                        f89Var.B0 = false;
                        f89Var.A0 = System.currentTimeMillis() + 60000;
                        f89Var.C2 = -1;
                    }
                    if (f89Var.w0) {
                        f89Var.i1(q69Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
