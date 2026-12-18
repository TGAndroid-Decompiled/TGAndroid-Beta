package defpackage;

import android.text.TextUtils;
public final class zf9 implements yvc {
    public final byte a;
    public final hg9 b;
    public final String c;

    public zf9(hg9 hg9Var, String str, byte b) {
        this.a = b;
        this.b = hg9Var;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        String str = this.c;
        hg9 hg9Var = this.b;
        re9 re9Var = (re9) obj;
        switch (b) {
            case 0:
                if (TextUtils.equals(hg9Var.d, str)) {
                    if (hg9Var.x0 == null) {
                        z = true;
                    }
                    hg9Var.x0 = re9Var;
                    if (!hg9Var.z0) {
                        if (z) {
                            hg9Var.w0.a(re9Var);
                            hg9Var.invalidate();
                            return;
                        }
                        hg9Var.i1(re9Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (TextUtils.equals(hg9Var.e, str)) {
                    hg9Var.y0 = re9Var;
                    if (hg9Var.z0 && hg9Var.A0 && hg9Var.E0) {
                        hg9Var.E0 = false;
                        hg9Var.D0 = System.currentTimeMillis() + 60000;
                        hg9Var.F2 = -1;
                    }
                    if (hg9Var.z0) {
                        hg9Var.i1(re9Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
