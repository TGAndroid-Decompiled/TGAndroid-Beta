package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
public class yy6 extends rh3 {
    public boolean B0 = false;
    public qp C0;
    public l07 D0;

    public yy6() {
        this.r0 = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override
    public final Dialog P() {
        if (this.B0) {
            tz6 tz6Var = new tz6(n());
            this.C0 = tz6Var;
            Q();
            tz6Var.f(this.D0);
        } else {
            xy6 xy6Var = new xy6(n());
            this.C0 = xy6Var;
            Q();
            xy6Var.h(this.D0);
        }
        return this.C0;
    }

    public final void Q() {
        l07 l07Var = this.D0;
        if (l07Var == null) {
            Bundle bundle = this.f;
            if (bundle != null) {
                l07Var = l07.b(bundle.getBundle("selector"));
                this.D0 = l07Var;
            }
            if (l07Var == null) {
                this.D0 = l07.c;
            }
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        int a;
        this.V = true;
        qp qpVar = this.C0;
        if (qpVar == null) {
            return;
        }
        int i = -2;
        if (this.B0) {
            tz6 tz6Var = (tz6) qpVar;
            Context context = tz6Var.n;
            if (!context.getResources().getBoolean(2131034115)) {
                a = -1;
            } else {
                a = y1f.a(context);
            }
            if (!context.getResources().getBoolean(2131034115)) {
                i = -1;
            }
            tz6Var.getWindow().setLayout(a, i);
            return;
        }
        xy6 xy6Var = (xy6) qpVar;
        xy6Var.getWindow().setLayout(y1f.a(xy6Var.getContext()), -2);
    }
}
