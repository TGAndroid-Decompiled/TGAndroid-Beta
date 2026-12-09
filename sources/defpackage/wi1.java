package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class wi1 extends gf9 {
    public final Activity c;
    public final iwb d;
    public final int e;
    public final yi1 f;

    public wi1(yi1 yi1Var, Activity activity, iwb iwbVar, int i) {
        this.f = yi1Var;
        this.c = activity;
        this.d = iwbVar;
        this.e = i;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        return true;
    }

    @Override
    public final int b() {
        oi7 oi7Var = xi7.s1(this.e).H3;
        if (oi7Var == null) {
            return 0;
        }
        return oi7Var.c.size();
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        boolean z;
        xi1 xi1Var = (xi1) ig9Var.a;
        lxb.h(nwb.d6, this.d, xi1Var);
        if (i == this.f.e) {
            z = true;
        } else {
            z = false;
        }
        xi1Var.s = z;
        xi1Var.w.f(z, true);
        xi1Var.invalidate();
        oi7 oi7Var = xi7.s1(this.e).H3;
        if (oi7Var != null) {
            ArrayList arrayList = oi7Var.c;
            if (i >= 0 && i < arrayList.size()) {
                xi1Var.a((ni7) arrayList.get(i));
            }
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        return new ig9(new xi1(this.f, this.c));
    }
}
