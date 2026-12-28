package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
public class w07 extends cj3 {
    public boolean E0 = false;
    public pq F0;
    public i27 G0;

    public w07() {
        this.u0 = true;
        Dialog dialog = this.z0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override
    public final Dialog P() {
        if (this.E0) {
            q17 q17Var = new q17(n());
            this.F0 = q17Var;
            Q();
            q17Var.f(this.G0);
        } else {
            v07 v07Var = new v07(n());
            this.F0 = v07Var;
            Q();
            v07Var.h(this.G0);
        }
        return this.F0;
    }

    public final void Q() {
        i27 i27Var = this.G0;
        if (i27Var == null) {
            Bundle bundle = this.f;
            if (bundle != null) {
                i27Var = i27.b(bundle.getBundle("selector"));
                this.G0 = i27Var;
            }
            if (i27Var == null) {
                this.G0 = i27.c;
            }
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        int a;
        this.Y = true;
        pq pqVar = this.F0;
        if (pqVar == null) {
            return;
        }
        int i = -2;
        if (this.E0) {
            q17 q17Var = (q17) pqVar;
            Context context = q17Var.n;
            if (!context.getResources().getBoolean(2131034115)) {
                a = -1;
            } else {
                a = bsh.a(context);
            }
            if (!context.getResources().getBoolean(2131034115)) {
                i = -1;
            }
            q17Var.getWindow().setLayout(a, i);
            return;
        }
        v07 v07Var = (v07) pqVar;
        v07Var.getWindow().setLayout(bsh.a(v07Var.getContext()), -2);
    }
}
