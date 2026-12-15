package defpackage;

import android.text.TextUtils;
public final class xzc implements xmc {
    public final byte a;
    public final o61 b;
    public final vy0 c;
    public final yxb d;

    public xzc(o61 o61Var, vy0 vy0Var, yxb yxbVar, byte b) {
        this.a = b;
        this.b = o61Var;
        this.c = vy0Var;
        this.d = yxbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        yxb yxbVar = this.d;
        vy0 vy0Var = this.c;
        o61 o61Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                o61Var.setLoading(false);
                if (!TextUtils.isEmpty(str)) {
                    new m41(vy0Var.E, yxbVar).f0(str, false);
                    return;
                } else {
                    vy0Var.dismiss();
                    return;
                }
            default:
                o61Var.setLoading(false);
                if (str != null) {
                    new m41(vy0Var.E, yxbVar).f0(str, false);
                    return;
                } else {
                    vy0Var.dismiss();
                    return;
                }
        }
    }
}
