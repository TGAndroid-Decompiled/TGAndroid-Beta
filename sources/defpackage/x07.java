package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
public class x07 extends pi3 {
    public boolean B0 = false;
    public dq C0;
    public j27 D0;

    public x07() {
        this.r0 = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override
    public final Dialog P() {
        if (this.B0) {
            s17 s17Var = new s17(n());
            this.C0 = s17Var;
            Q();
            s17Var.f(this.D0);
        } else {
            w07 w07Var = new w07(n());
            this.C0 = w07Var;
            Q();
            w07Var.h(this.D0);
        }
        return this.C0;
    }

    public final void Q() {
        j27 j27Var = this.D0;
        if (j27Var == null) {
            Bundle bundle = this.f;
            if (bundle != null) {
                j27Var = j27.b(bundle.getBundle("selector"));
                this.D0 = j27Var;
            }
            if (j27Var == null) {
                this.D0 = j27.c;
            }
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        int a;
        this.V = true;
        dq dqVar = this.C0;
        if (dqVar == null) {
            return;
        }
        int i = -2;
        if (this.B0) {
            s17 s17Var = (s17) dqVar;
            Context context = s17Var.n;
            if (!context.getResources().getBoolean(2131034115)) {
                a = -1;
            } else {
                a = w4f.a(context);
            }
            if (!context.getResources().getBoolean(2131034115)) {
                i = -1;
            }
            s17Var.getWindow().setLayout(a, i);
            return;
        }
        w07 w07Var = (w07) dqVar;
        w07Var.getWindow().setLayout(w4f.a(w07Var.getContext()), -2);
    }
}
