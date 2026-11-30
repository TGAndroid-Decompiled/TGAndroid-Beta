package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
public class ww6 extends fg3 {
    public boolean B0 = false;
    public dp C0;
    public iy6 D0;

    public ww6() {
        this.r0 = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override
    public final Dialog P() {
        if (this.B0) {
            rx6 rx6Var = new rx6(n());
            this.C0 = rx6Var;
            Q();
            rx6Var.f(this.D0);
        } else {
            vw6 vw6Var = new vw6(n());
            this.C0 = vw6Var;
            Q();
            vw6Var.h(this.D0);
        }
        return this.C0;
    }

    public final void Q() {
        iy6 iy6Var = this.D0;
        if (iy6Var == null) {
            Bundle bundle = this.f;
            if (bundle != null) {
                iy6Var = iy6.b(bundle.getBundle("selector"));
                this.D0 = iy6Var;
            }
            if (iy6Var == null) {
                this.D0 = iy6.c;
            }
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        int a;
        this.V = true;
        dp dpVar = this.C0;
        if (dpVar == null) {
            return;
        }
        int i = -2;
        if (this.B0) {
            rx6 rx6Var = (rx6) dpVar;
            Context context = rx6Var.n;
            if (!context.getResources().getBoolean(2131034115)) {
                a = -1;
            } else {
                a = eye.a(context);
            }
            if (!context.getResources().getBoolean(2131034115)) {
                i = -1;
            }
            rx6Var.getWindow().setLayout(a, i);
            return;
        }
        vw6 vw6Var = (vw6) dpVar;
        vw6Var.getWindow().setLayout(eye.a(vw6Var.getContext()), -2);
    }
}
