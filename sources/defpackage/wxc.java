package defpackage;

import android.text.TextUtils;
public final class wxc implements xkc {
    public final byte a;
    public final l61 b;
    public final vy0 c;
    public final ewb d;

    public wxc(l61 l61Var, vy0 vy0Var, ewb ewbVar, byte b) {
        this.a = b;
        this.b = l61Var;
        this.c = vy0Var;
        this.d = ewbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ewb ewbVar = this.d;
        vy0 vy0Var = this.c;
        l61 l61Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                l61Var.setLoading(false);
                if (!TextUtils.isEmpty(str)) {
                    new m41(vy0Var.E, ewbVar).f0(str, false);
                    return;
                } else {
                    vy0Var.dismiss();
                    return;
                }
            default:
                l61Var.setLoading(false);
                if (str != null) {
                    new m41(vy0Var.E, ewbVar).f0(str, false);
                    return;
                } else {
                    vy0Var.dismiss();
                    return;
                }
        }
    }
}
