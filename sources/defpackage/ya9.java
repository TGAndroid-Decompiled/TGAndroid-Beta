package defpackage;

import android.text.TextUtils;
public final class ya9 implements cqc {
    public final byte a;
    public final hb9 b;
    public final String c;

    public ya9(hb9 hb9Var, String str, byte b) {
        this.a = b;
        this.b = hb9Var;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        String str = this.c;
        hb9 hb9Var = this.b;
        s99 s99Var = (s99) obj;
        switch (b) {
            case 0:
                if (TextUtils.equals(hb9Var.d, str)) {
                    if (hb9Var.u0 == null) {
                        z = true;
                    }
                    hb9Var.u0 = s99Var;
                    if (!hb9Var.w0) {
                        if (z) {
                            hb9Var.t0.a(s99Var);
                            hb9Var.invalidate();
                            return;
                        }
                        hb9Var.i1(s99Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (TextUtils.equals(hb9Var.e, str)) {
                    hb9Var.v0 = s99Var;
                    if (hb9Var.w0 && hb9Var.x0 && hb9Var.B0) {
                        hb9Var.B0 = false;
                        hb9Var.A0 = System.currentTimeMillis() + 60000;
                        hb9Var.C2 = -1;
                    }
                    if (hb9Var.w0) {
                        hb9Var.i1(s99Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
