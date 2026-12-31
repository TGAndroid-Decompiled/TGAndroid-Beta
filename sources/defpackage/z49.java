package defpackage;

import android.text.TextUtils;
public final class z49 implements yjf {
    public final byte a;
    public final h59 b;
    public final String c;

    public z49(h59 h59Var, String str, byte b) {
        this.a = b;
        this.b = h59Var;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        String str = this.c;
        h59 h59Var = this.b;
        q39 q39Var = (q39) obj;
        switch (b) {
            case 0:
                if (TextUtils.equals(h59Var.d, str)) {
                    if (h59Var.x0 == null) {
                        z = true;
                    }
                    h59Var.x0 = q39Var;
                    if (!h59Var.z0) {
                        if (z) {
                            h59Var.w0.a(q39Var);
                            h59Var.invalidate();
                            return;
                        }
                        h59Var.i1(q39Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (TextUtils.equals(h59Var.e, str)) {
                    h59Var.y0 = q39Var;
                    if (h59Var.z0 && h59Var.A0 && h59Var.E0) {
                        h59Var.E0 = false;
                        h59Var.D0 = System.currentTimeMillis() + 60000;
                        h59Var.K2 = -1;
                    }
                    if (h59Var.z0) {
                        h59Var.i1(q39Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
