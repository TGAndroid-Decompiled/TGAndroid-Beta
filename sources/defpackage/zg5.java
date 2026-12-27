package defpackage;

import android.view.View;
public final class zg5 implements View.OnClickListener {
    public final byte a;
    public final jh5 b;

    public zg5(jh5 jh5Var, byte b) {
        this.a = b;
        this.b = jh5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        jh5 jh5Var = this.b;
        switch (b) {
            case 0:
                if (!jh5Var.a() && !jh5Var.d) {
                    jh5Var.d = false;
                    if (!jh5Var.f) {
                        jh5Var.f = true;
                        jh5Var.b.c();
                    }
                    if (!jh5Var.e) {
                        jh5Var.a.dismiss();
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!jh5Var.a() && !jh5Var.d) {
                    jh5Var.d = false;
                    if (!jh5Var.f) {
                        jh5Var.f = true;
                        jh5Var.b.c();
                    }
                    if (!jh5Var.e) {
                        jh5Var.a.dismiss();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
