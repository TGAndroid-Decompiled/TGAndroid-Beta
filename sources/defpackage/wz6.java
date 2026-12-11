package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
public class wz6 extends ci3 {
    public boolean B0 = false;
    public cq C0;
    public j17 D0;

    public wz6() {
        this.r0 = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override
    public final Dialog P() {
        if (this.B0) {
            s07 s07Var = new s07(n());
            this.C0 = s07Var;
            Q();
            s07Var.f(this.D0);
        } else {
            vz6 vz6Var = new vz6(n());
            this.C0 = vz6Var;
            Q();
            vz6Var.h(this.D0);
        }
        return this.C0;
    }

    public final void Q() {
        j17 j17Var = this.D0;
        if (j17Var == null) {
            Bundle bundle = this.f;
            if (bundle != null) {
                j17Var = j17.b(bundle.getBundle("selector"));
                this.D0 = j17Var;
            }
            if (j17Var == null) {
                this.D0 = j17.c;
            }
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        int a;
        this.V = true;
        cq cqVar = this.C0;
        if (cqVar == null) {
            return;
        }
        int i = -2;
        if (this.B0) {
            s07 s07Var = (s07) cqVar;
            Context context = s07Var.n;
            if (!context.getResources().getBoolean(2131034115)) {
                a = -1;
            } else {
                a = o2f.a(context);
            }
            if (!context.getResources().getBoolean(2131034115)) {
                i = -1;
            }
            s07Var.getWindow().setLayout(a, i);
            return;
        }
        vz6 vz6Var = (vz6) cqVar;
        vz6Var.getWindow().setLayout(o2f.a(vz6Var.getContext()), -2);
    }
}
